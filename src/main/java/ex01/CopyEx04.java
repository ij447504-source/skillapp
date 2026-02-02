package ex01;


import lombok.Data;

import java.util.ArrayList;
import java.util.List;

//게시글
@Data
class Board{ //1
    private int id;
    private String title;
    private String content;
    private List<Reply> replies = new ArrayList<>();
    //private String jiyun;

}

//댓글읽기
@Data
class Reply{ //N
    private int id;
    private String comment;
}

@Data
class DetailDTO { //Board 기준, DetailDTO로 들어갔을 때 원하는 것만 보여주고 싶어!
    private int id;
    private String title;
    private String content;
    private List<String> comments = new ArrayList<>(); // 댓글 여러개 뿌리기
    // null을 주고 싶지 않아 리스트 사용
    //private String jiyun;


    public DetailDTO(Board board) {
        this.id = board.getId();
        this.title = board.getTitle();
        this.content = board.getContent();
        this.comments = board.getReplies().stream() //r1,r2,r3_너 뭐할건데? 댓글 스트림에 던질래!
                .map(r->r.getComment()) //가공해봐~~
                .limit(2)//2개만 수집, 어부가 가서 이게 맞나 다른가? 보는 것
                .toList(); //나열해조



        // comments
//        for (Reply reply : board.getReplies())
//            if (reply.getId() < 3) {
//                this.comments.add(reply.getComment());
//            }
        // this.jiyun = board.getJiyun();
    }
}



public class CopyEx04 {
    public static void main(String[] args) {
        // 1. setter
        Reply r1 = new Reply();
        r1.setId(1);
        r1.setComment("댓글1");

        Reply r2 = new Reply();
        r2.setId(2);
        r2.setComment("댓글2");

        Reply r3 = new Reply();
        r3.setId(3);
        r3.setComment("댓글3");

        Board board = new Board();
        board.setId(1);
        board.setTitle("제목1");
        board.setContent("내용1");
        board.setReplies(List.of(r1, r2, r3));
        //board.setJiyun("지윤");

        //2. 옮기기 (객체복사)_객체만 넘기면 됨
        DetailDTO detailDTO = new DetailDTO(board);
        System.out.println(detailDTO);
    }
}
