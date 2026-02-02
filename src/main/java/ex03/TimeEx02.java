package ex03;

import java.time.LocalDateTime;

public class TimeEx02 {
    public static void main(String[] args) {
        //1. 로컬 데이트 타임(벽시계-문자열로 박힌 시계)
        //초는 정밀하게 변경가능하지만 이것은 불가(나라를 알 수 없음)
        //하지만 다량의 함수를 소유
        LocalDateTime now1 = LocalDateTime.now();
        // 년 월 일
        System.out.println("년월일을 출력해보아요============");
        System.out.println("Year : " + now1.getYear());
        System.out.println("Month : " + now1.getMonth());
        System.out.println("DayOfMonth : " + now1.getDayOfMonth());
        System.out.println("DayOfWeek : " + now1.getDayOfWeek());
        System.out.println("DayOfYear : " + now1.getDayOfYear());

        // 시간
        System.out.println("시간을 출력해봅니다============");
        System.out.println("Hour : " + now1.getHour());
        System.out.println("Min : " + now1.getMinute());
        System.out.println("Second : " + now1.getSecond());

        System.out.println("날짜를 계산해보세요(지윤버전)============");
        //시간더하기!! 날짜더하기
        System.out.println(now1.getHour()+1);
        System.out.println(now1.getMinute()+1);
        System.out.println(now1.getSecond()+1);

        System.out.println("날짜를 계산해보세요(강사님버전)=====");
        System.out.println(now1.plusDays(2));
        System.out.println(now1.plusHours(3));

        //2026-01-30T15:43:11.740733800 - 한국의 벽시계는 미국에 가도 시간이 동일함
        //2026-01-30T06:43:11.740733800Z - UTC시간(글로벌)





    }
}
