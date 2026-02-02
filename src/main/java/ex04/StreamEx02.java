package ex04;

import java.util.List;

public class StreamEx02 {
    public static void main(String[] args) {
        // [[1,2,3]. [4, 5], [6,7,8,9]]
        List<List<Integer>> matrix = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of(6, 7, 8, 9)
        );

        //[1,2,3]. [4, 5], [6,7,8,9]

        // 플랫맵 : 1,2,3,4,5,6,7,8,9
        // toList : [1,2,3,4,5,6,7,8,9]
        // 중간연산으로 필터링도 쉬움, 직렬!!
        List<Integer> newList = matrix.stream()
                .flatMap(list -> list.stream())
                .filter(i->i>5) // 5보다 큰 것을 찾아줘!
                .toList();

        for (Integer i : newList){
            System.out.println(i);
        }
    }
}
