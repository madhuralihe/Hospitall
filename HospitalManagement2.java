package jdbc;
import java.sql.*;
import java.util.Scanner;

public class HospitalManagement2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root",
                "vera"
            );

            System.out.println("Database Connected!");

            int choice = 0;

            while (choice != 13) {

                System.out.println("\n--- HOSPITAL MANAGEMENT ---");
                System.out.println("1. Insert Patients");
                System.out.println("2. Display Patients");
                System.out.println("3. Search Patient");
                System.out.println("4. Patients Age Above 50");
                System.out.println("5. Update Phone");
                System.out.println("6. Delete Patient");
                System.out.println("7. Insert Doctor");
                System.out.println("8. Search Doctor");
                System.out.println("9. Book Appointment");
                System.out.println("10. Display Patient and Doctor");
                System.out.println("11. Count Patients");
                System.out.println("12. Count Appointments");
                System.out.println("13. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                // 1. Insert 5 Patients
                if (choice == 1) {

                    String sql = "INSERT INTO patients2(name,age,gender,phone,address) VALUES(?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    for (int i = 1; i <= 5; i++) {

                        System.out.print("Enter Name: ");
                        String name = sc.next();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter Gender: ");
                        String gender = sc.next();

                        System.out.print("Enter Phone: ");
                        String phone = sc.next();

                        System.out.print("Enter Address: ");
                        String address = sc.next();

                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, gender);
                        ps.setString(4, phone);
                        ps.setString(5, address);

                        ps.executeUpdate();
                    }

                    System.out.println("5 Patients Inserted!");
                    ps.close();
                }

                // 2. Display Patients
                else if (choice == 2) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery("SELECT * FROM patients2");

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("patient_id") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("age") + " " +
                            rs.getString("phone")
                        );
                    }

                    rs.close();
                    st.close();
                }

                // 3. Search Patient
                else if (choice == 3) {

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM patients2 WHERE patient_id=?");

                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Age: " + rs.getInt("age"));
                        System.out.println("Phone: " + rs.getString("phone"));
                    } else {
                        System.out.println("Patient Not Found");
                    }

                    rs.close();
                    ps.close();
                }

                // 4. Patients Age Above 50
                else if (choice == 4) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(
                        "SELECT * FROM patients2 WHERE age > 50");

                    while (rs.next()) {
                        System.out.println(
                            rs.getString("name") + " " +
                            rs.getInt("age")
                        );
                    }

                    rs.close();
                    st.close();
                }

                // 5. Update Phone
                else if (choice == 5) {

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Phone: ");
                    String phone = sc.next();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE patients2 SET phone=? WHERE patient_id=?");

                    ps.setString(1, phone);
                    ps.setInt(2, id);

                    int n = ps.executeUpdate();

                    if (n > 0)
                        System.out.println("Phone Updated!");
                    else
                        System.out.println("Patient Not Found!");

                    ps.close();
                }

                // 6. Delete Patient
                else if (choice == 6) {

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM patients2 WHERE patient_id=?");

                    ps.setInt(1, id);

                    int n = ps.executeUpdate();

                    if (n > 0)
                        System.out.println("Patient Deleted!");
                    else
                        System.out.println("Patient Not Found!");

                    ps.close();
                }

                // 7. Insert Doctor
                else if (choice == 7) {

                    System.out.print("Enter Doctor Name: ");
                    String name = sc.next();

                    System.out.print("Enter Specialization: ");
                    String sp = sc.next();

                    System.out.print("Enter Phone: ");
                    String phone = sc.next();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO doctors(name,specialization,phone) VALUES(?,?,?)");

                    ps.setString(1, name);
                    ps.setString(2, sp);
                    ps.setString(3, phone);

                    ps.executeUpdate();

                    System.out.println("Doctor Added!");

                    ps.close();
                }

                // 8. Search Doctor
                else if (choice == 8) {

                    System.out.print("Enter Specialization: ");
                    String sp = sc.next();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM doctors WHERE specialization=?");

                    ps.setString(1, sp);

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("doctor_id") + " " +
                            rs.getString("name") + " " +
                            rs.getString("specialization")
                        );
                    }

                    rs.close();
                    ps.close();
                }

                // 9. Book Appointment
                else if (choice == 9) {

                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.next();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO appointments(patient_id,doctor_id,appointment_date) VALUES(?,?,?)");

                    ps.setInt(1, pid);
                    ps.setInt(2, did);
                    ps.setDate(3, Date.valueOf(date));

                    ps.executeUpdate();

                    System.out.println("Appointment Booked!");

                    ps.close();
                }

                // 10. JOIN
                else if (choice == 10) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(
                        "SELECT patients2.name, doctors.name " +
                        "FROM appointments " +
                        "JOIN patients2 ON appointments.patient_id=patients2.patient_id " +
                        "JOIN doctors ON appointments.doctor_id=doctors.doctor_id");

                    while (rs.next()) {
                        System.out.println(
                            "Patient: " + rs.getString(1) +
                            " Doctor: " + rs.getString(2)
                        );
                    }

                    rs.close();
                    st.close();
                }

                // 11. Count Patients
                else if (choice == 11) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(
                        "SELECT COUNT(*) FROM patients2");

                    rs.next();

                    System.out.println("Total Patients: " + rs.getInt(1));

                    rs.close();
                    st.close();
                }

                // 12. Count Appointments
                else if (choice == 12) {

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(
                        "SELECT doctors.name, COUNT(appointments.appointment_id) " +
                        "FROM doctors LEFT JOIN appointments " +
                        "ON doctors.doctor_id=appointments.doctor_id " +
                        "GROUP BY doctors.doctor_id, doctors.name");

                    while (rs.next()) {
                        System.out.println(
                            "Doctor: " + rs.getString(1) +
                            " Appointments: " + rs.getInt(2)
                        );
                    }

                    rs.close();
                    st.close();
                }

                else if (choice == 13) {
                    System.out.println("Thank You!");
                }

                else {
                    System.out.println("Invalid Choice!");
                }
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
