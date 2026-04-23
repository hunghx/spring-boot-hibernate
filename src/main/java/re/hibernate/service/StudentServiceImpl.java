package re.hibernate.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.hibernate.repository.IStudentRepository;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements IStudentService {
    private final IStudentRepository studentRepository;
    // Sinh viên thực hện đăng ki môn
    // Xem danh sách môn học
    // chọn các môn cần đăng kí
    // kiểm tra slot từng môn
    // Gửi yêu cầu đăng kí : INSERT
    // nếu yêu cầu đc chấp nhận thì trừ slot của các lớp đăng kí đi: UPDATE
    // Transaction phải được định nghĩa ở service


    @Override
    @Transactional
    public boolean registerSubject() {

    }
}
