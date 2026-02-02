package ex02;

//이름있는 생성자 만들기!
//static 활용
//객체 복사가 아닌 객체 생성개념

import lombok.Data;

//권한
@Data
class User{
    private int id;
    private String username;
    private String password;
    private String type; // 선생, 학생 (type이 선생이면 하단 2개의 내용)

    // 학생
    private String classRoom; //교실
    private String classYear; //학년



    // 선생
    private String subject; // 담당 과목
    private String teacherName; //이름


    private User(){} //외부에서 new를 생성 못함
    //new 하는 방법 createTeacher,createStudent 밖에 없음.




    //공통 2개와 선생2개
    //static
    public static User createTeacher(int id, String username, String password, String subject, String teacherName){
        User user = new User();
        //나의 내부는 getter,setter 불필요
        user.id = id;
        user.username = username;
        user.password = password;
        user.setType("선생");
        user.subject = subject;
        user.teacherName = teacherName;

        return user;
    }

    public static User createStudent(int id, String username, String password, String classRoom, String classYear){
        User user = new User();
        //나의 내부는 getter,setter 불필요
        user.id = id;
        user.username = username;
        user.password = password;
        user.setType("학생");
        user.classRoom = classRoom;
        user.classYear = classYear;

        return user;
    }


}






public class NamedEx02 {
    public static void main(String[] args) {
        User student = User.createStudent(1,"ssar","1234","101","3"); // stactic 호출한 것임.
        User teacher = User.createTeacher(2,"cos","1234","수학","코스"); // stactic 호출한 것임.

        System.out.println(student);
        System.out.println(teacher);



    }//main 끝
}
