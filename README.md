# For code - go to master branch
# student-management-system-using-mysql
student-management-system-using-mysql

To create db and tables in mysql
1. create database student_management;
2. use student_management;
3. create table student(id int PRIMARY KEY AUTO_INCREMENT,stud_name VARCHAR(20),age int,sem int,dept VARCHAR(10));
4. desc student; (To see columns of table)
5. select * from student; (To see inserted elements in table)

CRUD operations performed using core java with mysql
1. Add student
2. Delete student
3. Update Student
4. View Students
5. Search Student

To connect Mysql
1. Download mysql-connector-j-9.7.0 from browser
2. Add this jar in Project Structure -> Modules -> Dependencies -> Add jar -> Click ok
3. This is done to connect driver to perform queries through jdbc.
4. Driver name is "com.mysql.cj.jdbc.Driver".In newer versions of MySQL Connector/J, you usually do not need to write the driver class name manually.when you added the MySQL Connector JAR/library, the JDBC system automatically detected and loaded the driver.
5. And "jdbc:mysql://localhost:3306/student_management" is called as JDBC URL or database connection URL. Along with this we need to give username as root and pw as your mysql pw 
