#!/bin/bash
# Turns each story in user_stories.md into its own GitHub issue

mkdir -p .issues-tmp # scratch folder for one file per story

# Strip Windows line endings, then split the file on the --- lines
tr -d '\r' < user_stories.md | awk -v RS='\n---\n' 'NR > 1 {
    file = sprintf(".issues-tmp/story_%02d.md", NR - 1)
    print > file
    close(file)
}'

for story in .issues-tmp/story_*.md; do
    title=$(grep -m1 '^### ' "$story" | sed 's/^### //') # the ### line becomes the issue title
    echo "Creating issue: $title"
    gh issue create --title "$title" --body-file "$story"
done

rm -rf .issues-tmp # clean up the scratch files
echo "Done. Check the Issues tab on GitHub."