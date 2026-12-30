USE cms; -- work in the clinic database

DROP PROCEDURE IF EXISTS GetDailyAppointmentReportByDoctor; -- safe to re-run the file
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByMonth; -- safe to re-run the file
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByYear; -- safe to re-run the file

DELIMITER $ -- $ now ends a command, so the ; inside BEGIN stays put

CREATE PROCEDURE GetDailyAppointmentReportByDoctor( -- daily report
    IN report_date DATE -- the day to report on
)
BEGIN -- procedure body starts
    SELECT -- columns for the report
        d.name AS doctor_name, -- doctor's name from the doctor table
        a.appointment_time, -- when the appointment is
        a.status, -- 0 scheduled, 1 completed
        p.name AS patient_name, -- patient's name from the patient table
        p.phone AS patient_phone -- patient's phone number
    FROM appointment a -- start from appointments, nicknamed a
    JOIN doctor d ON a.doctor_id = d.id -- match each appointment to its doctor
    JOIN patient p ON a.patient_id = p.id -- match each appointment to its patient
    WHERE DATE(a.appointment_time) = report_date -- keep only that day
    ORDER BY d.name, a.appointment_time; -- group by doctor, then earliest first
END $ -- procedure body ends

CREATE PROCEDURE GetDoctorWithMostPatientsByMonth( -- busiest doctor in a month
    IN input_month INT, -- month number, 1 to 12
    IN input_year INT -- year, for example 2025
)
BEGIN -- procedure body starts
    SELECT -- what to return
        doctor_id, -- which doctor
        COUNT(patient_id) AS patients_seen -- how many appointments they had
    FROM appointment -- only the appointment table is needed
    WHERE MONTH(appointment_time) = input_month -- that month
      AND YEAR(appointment_time) = input_year -- in that year
    GROUP BY doctor_id -- one count per doctor
    ORDER BY patients_seen DESC -- highest count first
    LIMIT 1; -- keep only the top doctor
END $ -- procedure body ends

CREATE PROCEDURE GetDoctorWithMostPatientsByYear( -- busiest doctor in a year
    IN input_year INT -- year, for example 2025
)
BEGIN -- procedure body starts
    SELECT -- what to return
        doctor_id, -- which doctor
        COUNT(patient_id) AS patients_seen -- how many appointments they had
    FROM appointment -- only the appointment table is needed
    WHERE YEAR(appointment_time) = input_year -- that year
    GROUP BY doctor_id -- one count per doctor
    ORDER BY patients_seen DESC -- highest count first
    LIMIT 1; -- keep only the top doctor
END $ -- procedure body ends

DELIMITER ; -- back to normal