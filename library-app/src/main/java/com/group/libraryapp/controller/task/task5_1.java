package com.group.libraryapp.controller.task;

import java.util.Scanner;

public class task5_1 {

    public static void main(String[] args) throws Exception {
        System.out.print("숫자를 입력하세요: ");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        int num = 0;
        int[] stack = new int[6];

        for(int i = 0; i < a; i++){
            int rand = (int)Math.floor(Math.random() * 6);
            stack[rand]++;
        }

        for(int i = 0; i < stack.length; i++){
            System.out.printf((i+1) + "은 %d번 나왔습니다.", stack[i]);
        }
    }
}
