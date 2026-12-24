import java.util.ArrayList;

public class Java30StudentList {
    public static void main(String[] args) {
        // 학생 객체를 저장할 리스트 생성
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("kim", 80));
        students.add(new Student("lee", 70));
        students.add(new Student("park", 90));

        // 학생 검색 및 점수 변경
        for (Student s : students) {
            if (s.getName().equals("lee")) {
                s.setScore(95);
            }
        }

        float total = 0;
        int count = 0;

        // 첫 번째 학생을 최고 점수 비교 기준으로 설정
        Student max = students.get(0);

        // 학생 정보 출력, 합계 계산 및 최고 점수 검색
        for (Student s : students) {
            System.out.println(s.getName() + " : " + s.getScore());

            total += s.getScore();
            count++;

            if (s.getScore() >= max.getScore()) {
                max = s;
            }
        }

        System.out.printf("평균 : %.2f%n", total / count);
        System.out.println("최고 점수 : " + max.getName() + ", " + max.getScore());
    }

    static class Student {
        private String name;
        private int score;

        Student(String name, int score) {
            this.name = name;
            this.score = score;
        }

        String getName() {
            return name;
        }

        int getScore() {
            return score;
        }

        // 유효한 범위에서만 점수 변경
        void setScore(int score) {
            if (score >= 0 && score <= 100) {
                this.score = score;
            }
        }
    }
}