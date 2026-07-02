package shuuriye.studentmsca231.Service;

import org.springframework.stereotype.Service;
import shuuriye.studentmsca231.Model.Address;
import shuuriye.studentmsca231.Model.Student;
import shuuriye.studentmsca231.Repository.StudentRepository;
import shuuriye.studentmsca231.dto.StudentResponse;
import shuuriye.studentmsca231.dto.StudentRequest;

import java.util.Collection;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //operations
    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        return StudentResponse.from(student);
    }

    public Collection<StudentResponse> getAllStudents() {
        return StudentResponse.from(studentRepository.findAll());
    }

    public StudentResponse  createStudent(StudentRequest student) {
      //dto -> entity


        Address newAddress = new Address();
        newAddress.setStreet(student.getAddress().getStreet());
        newAddress.setCity(student.getAddress().getCity());

        Student newStudent = new Student();
        newStudent.setAddress(newAddress);
        newStudent.setName(student.getName());
        newStudent.setEmail(student.getEmail());
        newStudent.setPasscode("just");
        newStudent.setCourses(student.getCourses());

        Student savedStudent = studentRepository.save(newStudent);
        savedStudent.setPasscode(savedStudent.getId() + "just");
        savedStudent = studentRepository.save(savedStudent);
        return StudentResponse.from(savedStudent);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public void updateStudent( StudentRequest request){
        Student student = studentRepository.findById(request.getId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + request.getId()));

        Address address = student.getAddress();
        if (address == null) {
            address = new Address();
        }

        address.setCity(request.getAddress().getCity());
        address.setStreet(request.getAddress().getStreet());

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setAddress(address);
        student.setCourses(request.getCourses());

        studentRepository.save(student);
    }
}
