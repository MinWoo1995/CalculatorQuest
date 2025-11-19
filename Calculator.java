package Task;

//하나의 클래스(Calculator)에서 모든 기능 구현
//사용자 입력을 받아 사칙연산 수행->Scanner활용
//Scanner, if/switch 문법 활용
//콘솔 기반 입출력 처리
//필수 구현 기능
// [사칙연산(+,-,*,/)]
// [사용자 인터페이스]-실제 실행시 콘솔창에 보여지는 레이아웃
/*
=== Java 계산기 ===
첫 번째 숫자를 입력하세요: 10
연산자를 입력하세요 (+, -, *, /): +
두 번째 숫자를 입력하세요: 5
결과: 10.0 + 5.0 = 15.0

계속 계산하시겠습니까? (y/n): y->while 무한루프 구성하되 n입력시 탈출하여 종료하도록하기
*/
//필수 예외 처리
//0으로 나누기 방지->0으로 나누기를 할시 0으로 나눌수없다고 안내후 계속 할지말지 물어보기
//잘못된 연산자 입력 처리->주어진 사칙연산 외 입력시 가능한 연산 출력
//숫자가 아닌 입력 처리->숫자가 아닌 입력시 숫자만 입력하라고 출력

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        //사용할 변수 선언
        double firstNumber = 0;
        String calculationType ="";
        double secondNumber = 0;
        double result = 0;

        //사용할 객체 생성
        Scanner sc = new Scanner(System.in);

        //계속 계산을 원할수 있기때문에 while 무한루프로 구성
        while(true){
            System.out.println("=== Java 계산기 ===");

            while(true){
                //첫번째 숫자 입력받기
                System.out.print("첫 번째 숫자를 입력하세요:");
                String input1 = sc.nextLine();//사용자 입력
                boolean condtion = true;
                int dotCount = 0;

                if (input1.length() == 0 ||input1.equals("-")||input1.equals(".")) { // 빈 문자열 검사
                    condtion = false;
                } else {
                    for (int i = 0; i < input1.length(); i++) {
                        char c = input1.charAt(i);

                        if (c >= '0' && c <= '9') {
                            continue; // 숫자는 OK
                        } else if (c == '.') {
                            dotCount++;
                            if (dotCount > 1) { // 소수점이 2개 이상이면 오류 출력
                                condtion = false;
                                break;
                            }
                        } else if (c == '-') {
                            if (i != 0) { // '-'는 문자열 맨 앞에만 허용
                                condtion = false;
                                break;
                            }
                        } else {
                            condtion = false; // 숫자, '.', '-' 외 문자 존재 오류출력
                            break;
                        }
                    }
                }

                if (condtion) {
                    double num1 = Double.parseDouble(input1);//모든 유효성 검사를 통과한 입력값을 double형을 변환
                    firstNumber=num1;//변환된 값을 firstNumber 저장
                    break;
                } else {
                    System.out.println("실수외 문자나 특수문자는 입력이 불가합니다");
                    System.out.println(".은 한개만 입력가능하며 - 단독입력 불가합니다");
                }


            }

            while(true){
                //원하는 연산 입력받기
                System.out.print("연산자를 입력하세요 (+, -, *, /):");
                String intype = sc.nextLine();

                //연산자 입력 검증
                if(intype.equals("+") || intype.equals("-") || intype.equals("*") || intype.equals("/")){
                    calculationType=intype;
                    //sc.nextLine();<-프로그램이 진행되지 않고 기다리는 문제발생[문제]
                    //nextLine()은 숫자 같은 입력후에만 삽입하여 줄바꿈을 해서 버퍼를 초기화 해줘야한다[해결]
                    break;  // 올바른 연산자 입력 시 while 탈출
                } else {
                    System.out.println("(+, -, *, /)중에서 연산자를 입력해주세요.");//이외 답변시 재입력 요청
                }


            }

            while(true){
                //두번째 숫자 입력받기
                System.out.print("두 번째 숫자를 입력하세요:");
                String input2 = sc.nextLine();//사용자 입력
                boolean condtion = true;
                int dotCount = 0;

                if (input2.length() == 0 ||input2.equals("-")||input2.equals(".")) { // 빈 문자열 검사
                    condtion = false;
                } else {
                    for (int i = 0; i < input2.length(); i++) {
                        char c = input2.charAt(i);

                        if (c >= '0' && c <= '9') {
                            continue; // 숫자는 OK
                        } else if (c == '.') {
                            dotCount++;
                            if (dotCount > 1) { // 소수점이 2개 이상이면 오류 출력
                                condtion = false;
                                break;
                            }
                        } else if (c == '-') {
                            if (i != 0) { // '-'는 문자열 맨 앞에만 허용
                                condtion = false;
                                break;
                            }
                        } else {
                            condtion = false; // 숫자, '.', '-' 외 문자 존재 오류출력
                            break;
                        }
                    }
                }

                if (condtion) {
                    double num2 = Double.parseDouble(input2);//모든 유효성 검사를 통과한 입력값을 double형을 변환
                    secondNumber=num2;//변환된 값을 firstNumber 저장
                    break;
                } else {
                    System.out.println("실수외 문자나 특수문자는 입력이 불가합니다");
                    System.out.println(".은 한개만 입력가능하며 - 단독입력 불가합니다");
                }


            }

            //조건문을 통해 입력된 연산을 실행할 위치로 이동하여 연산 진행후 결과값 저장후 출력
            switch(calculationType){
                case "+":
                    result=firstNumber+secondNumber;
                    //결과값 출력
                    System.out.println("결과: "+firstNumber+" "+calculationType+" "+secondNumber+" "+"="+" "+result);
                    System.out.println("");
                    break;
                case "-":
                    result=firstNumber-secondNumber;
                    //결과값 출력
                    System.out.println("결과: "+firstNumber+" "+calculationType+" "+secondNumber+" "+"="+" "+result);
                    System.out.println("");
                    break;
                case "*":
                    result=firstNumber*secondNumber;
                    //결과값 출력
                    System.out.println("결과: "+firstNumber+" "+calculationType+" "+secondNumber+" "+"="+" "+result);
                    System.out.println("");
                    break;
                case "/":
                    if(secondNumber==0){
                        System.out.println("'/'연산시 0으로 나눌수 없습니다");
                        break;
                    }else if(true){
                        result=firstNumber/secondNumber;
                        //결과값 출력
                        System.out.println("결과: "+firstNumber+" "+calculationType+" "+secondNumber+" "+"="+" "+result);
                        System.out.println("");
                        break;
                    }

                default:
                    System.out.println("오류가 발생하였습니다.");
                    System.exit(0);//예상치 못한 오류 발생시 프로그램 종료
            }

                //계속 진행할 여부 확인
                //여부에 따른 프로그램 종료 또는 계속 진행 선택
                while(true){
                    System.out.print("계속 계산하시겠습니까? (y/n):");
                    String answer = sc.nextLine();
                    if(answer.equals("y") || answer.equals("Y") || answer.equals("n") || answer.equals("N")){
                        if(answer.equals("y")||answer.equals("Y")){
                            break;//알맞은 답변을 입력하고 계속진행을 원한다면 처음부터진행
                        }

                    } else{
                        System.out.println("오류발생(y,Y/n,N)중에서 입력해주세요!");//y,Y,n,N외 답변입력시 재입력 요청
                    }
                    if(answer.equals("n") || answer.equals("N")){
                        System.exit(0);//프로그램 종료
                    }

                }

        }

    }
}
