# User Story Template

**Title:**
_As a [user role], I want [feature/goal], so that [reason]._

**Acceptance Criteria:**
1. [Criteria 1]
2. [Criteria 2]
3. [Criteria 3]

**Priority:** [High/Medium/Low]
**Story Points:** [Estimated Effort in Points]
**Notes:**
- [Additional information or edge cases]

# Smart Clinic User Stories

## Admin User Stories

---
### Admin: Log into the portal

**Title:**
_As an admin, I want to log into the portal with my username and password, so that I can manage the platform securely._

**Acceptance Criteria:**
1. The login page accepts a username and password.
2. Correct details open the Admin dashboard.
3. Wrong details show an error message and do not log me in.

**Priority:** High
**Story Points:** 3
**Notes:**
- Passwords are never shown or stored in plain text.

---
### Admin: Log out of the portal

**Title:**
_As an admin, I want to log out of the portal, so that nobody else can use my session._

**Acceptance Criteria:**
1. A logout button is visible on every admin page.
2. Logging out ends the session and returns me to the login page.
3. Admin pages cannot be opened again after logout without logging in.

**Priority:** High
**Story Points:** 1
**Notes:**
- The login token is cleared on logout.

---
### Admin: Add a doctor

**Title:**
_As an admin, I want to add doctors to the portal, so that patients can find and book them._

**Acceptance Criteria:**
1. A form captures the doctor's name, specialty, email, phone and password.
2. Required fields are validated before saving.
3. The new doctor appears in the doctor list straight away.

**Priority:** High
**Story Points:** 3
**Notes:**
- A doctor with the same email cannot be added twice.

---
### Admin: Delete a doctor's profile

**Title:**
_As an admin, I want to delete a doctor's profile from the portal, so that doctors who have left no longer appear to patients._

**Acceptance Criteria:**
1. Each doctor in the list has a delete option.
2. The system asks me to confirm before deleting.
3. The doctor disappears from the list after deletion.

**Priority:** Medium
**Story Points:** 2
**Notes:**
- Decide what happens to that doctor's future appointments (cancel and notify patients).

---
### Admin: Report appointments per month

**Title:**
_As an admin, I want to run a stored procedure in the MySQL CLI to get the number of appointments per month, so that I can track how much the clinic is used._

**Acceptance Criteria:**
1. A stored procedure exists in MySQL for monthly appointment counts.
2. Running it in the MySQL CLI returns one row per month with a total.
3. The totals match the appointments saved in the database.

**Priority:** Medium
**Story Points:** 2
**Notes:**
- Months with no appointments can show a total of 0 or be left out.

## Patient User Stories

---
### Patient: View doctors without logging in

**Title:**
_As a patient, I want to view a list of doctors without logging in, so that I can explore my options before registering._

**Acceptance Criteria:**
1. The doctor list opens without an account.
2. Each doctor shows their name and specialty.
3. I can search or filter by name or specialty.

**Priority:** High
**Story Points:** 2
**Notes:**
- Booking still requires logging in.

---
### Patient: Sign up

**Title:**
_As a patient, I want to sign up using my email and password, so that I can book appointments._

**Acceptance Criteria:**
1. The sign-up form asks for name, email, password and phone number.
2. An email that is already registered is rejected with a clear message.
3. After signing up I can log in with my new details.

**Priority:** High
**Story Points:** 3
**Notes:**
- Validate the email format and a minimum password length.

---
### Patient: Log into the portal

**Title:**
_As a patient, I want to log into the portal, so that I can manage my bookings._

**Acceptance Criteria:**
1. I can log in with my email and password.
2. Correct details open my patient dashboard.
3. Wrong details show an error message.

**Priority:** High
**Story Points:** 2
**Notes:**
- Uses the same token-based login as the other roles.

---
### Patient: Log out of the portal

**Title:**
_As a patient, I want to log out of the portal, so that my account stays secure._

**Acceptance Criteria:**
1. A logout option is available on every patient page.
2. Logging out ends my session.
3. My bookings cannot be seen again until I log back in.

**Priority:** High
**Story Points:** 1
**Notes:**
- Important on shared or public computers.

---
### Patient: Book an appointment

**Title:**
_As a patient, I want to log in and book an hour-long appointment, so that I can consult with a doctor._

**Acceptance Criteria:**
1. I can choose a doctor, a date and an available time slot.
2. The appointment is saved for exactly one hour.
3. A slot that is already booked or marked unavailable cannot be chosen.

**Priority:** High
**Story Points:** 5
**Notes:**
- Two patients must never book the same doctor at the same time.

---
### Patient: View upcoming appointments

**Title:**
_As a patient, I want to view my upcoming appointments, so that I can prepare accordingly._

**Acceptance Criteria:**
1. My dashboard lists future appointments with the doctor, date and time.
2. Appointments are sorted from soonest to latest.
3. Past appointments are not shown in this list.

**Priority:** Medium
**Story Points:** 2
**Notes:**
- Show a friendly message when there are no upcoming appointments.

## Doctor User Stories

---
### Doctor: Log into the portal

**Title:**
_As a doctor, I want to log into the portal, so that I can manage my appointments._

**Acceptance Criteria:**
1. I can log in with my email and password.
2. Correct details open the Doctor dashboard.
3. Wrong details show an error message.

**Priority:** High
**Story Points:** 2
**Notes:**
- Doctors only see their own appointments.

---
### Doctor: Log out of the portal

**Title:**
_As a doctor, I want to log out of the portal, so that patient data stays protected._

**Acceptance Criteria:**
1. A logout button is available on every doctor page.
2. Logging out ends my session.
3. Patient details cannot be opened again without logging in.

**Priority:** High
**Story Points:** 1
**Notes:**
- Patient information is confidential.

---
### Doctor: View appointment calendar

**Title:**
_As a doctor, I want to view my appointment calendar, so that I can stay organized._

**Acceptance Criteria:**
1. I can see my appointments for a chosen day.
2. Each appointment shows the time and the patient's name.
3. I can move between dates.

**Priority:** High
**Story Points:** 3
**Notes:**
- Default view is today's appointments.

---
### Doctor: Mark unavailability

**Title:**
_As a doctor, I want to mark when I am unavailable, so that patients only see the slots I can actually take._

**Acceptance Criteria:**
1. I can block out dates or time slots.
2. Blocked slots no longer appear as available to patients.
3. I can remove a block if my plans change.

**Priority:** Medium
**Story Points:** 3
**Notes:**
- Slots that already have a booking need to be handled separately.

---
### Doctor: Update my profile

**Title:**
_As a doctor, I want to update my profile with my specialization and contact information, so that patients have up-to-date information._

**Acceptance Criteria:**
1. I can edit my specialty, phone number and email.
2. Changes are validated before saving.
3. Patients see the updated details in the doctor list.

**Priority:** Low
**Story Points:** 2
**Notes:**
- My login email change may need confirmation.

---
### Doctor: View patient details for upcoming appointments

**Title:**
_As a doctor, I want to view patient details for my upcoming appointments, so that I can be prepared._

**Acceptance Criteria:**
1. Each upcoming appointment links to the patient's details.
2. I can see the patient's contact details and past prescriptions.
3. I can only see patients who have appointments with me.

**Priority:** Medium
**Story Points:** 3
**Notes:**
- Prescriptions come from MongoDB, appointments from MySQL.