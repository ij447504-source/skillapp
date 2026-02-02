package ex03;

import com.sun.source.doctree.SystemPropertyTree;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class TimeEx01 {
    public static void main(String[] args) {
        // 1. 로컬 데이트 타임(UTC로 세팅되있음)
        LocalDateTime now1 = LocalDateTime.now();
        System.out.println(now1);


        // 2. zone을 설정해서 시간만들기 (X) _자기 나라껄로 쓰며 됨
        ZonedDateTime now2 = ZonedDateTime.now(ZoneOffset.UTC);
        System.out.println(now2);


        // 3. Instant 시간 (O)
        Instant now3 = Instant.now();
        System.out.println(now3);

        // 4. Timestamp (X) 1/1000 = 시간이 변환되서 출력되기에 위험
        //예시) 쿠폰사용시간 ~ 남았다.
        Timestamp now4 = new Timestamp(1000*300);
        System.out.println(now4);


        Timestamp now5 = new Timestamp(System.currentTimeMillis());
        System.out.println(System.currentTimeMillis());
        //1970.01.01 기준 2026.01.30 시간 : 1769758546560
        System.out.println(now5);

    }
}
