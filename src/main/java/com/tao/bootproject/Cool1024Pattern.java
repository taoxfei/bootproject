package com.tao.bootproject;

public class Cool1024Pattern {

    public static void main(String[] args) {
        // 打印顶部边框
        printLine('*', 30);
        System.out.println();

        // 打印数字部分
        printNumber('1', 5, 3, 2);
        printNumber('0', 5, 3, 2);
        printNumber('2', 5, 3, 2);
        printNumber('4', 5, 3, 2);

        // 打印底部边框
        System.out.println();
        printLine('*', 30);
    }

    private static void printNumber(char number, int width, int height, int spacing) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < 4; j++) { // 因为有四个数字
                printDigit((char) (number + j), width, i);
                for (int k = 0; k < spacing; k++) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    private static void printDigit(char digit, int width, int row) {
        switch (digit) {
            case '1':
                if (row == 0 || row == 1 || row == 2) {
                    printSpace(width - 1);
                    System.out.print("*");
                } else {
                    printLine('*', width);
                }
                break;
            case '0':
                if (row == 0 || row == 3) {
                    printLine('*', width);
                } else {
                    System.out.print("*");
                    printSpace(width - 2);
                    System.out.print("*");
                }
                break;
            case '2':
                if (row == 0 || row == 3) {
                    printLine('*', width);
                } else if (row == 1) {
                    System.out.print("*");
                    printSpace(width - 2);
                    System.out.print("*");
                } else {
                    printSpace(width - 1);
                    System.out.print("*");
                }
                break;
            case '4':
                if (row == 2) {
                    printLine('*', width);
                } else if (row < 2) {
                    System.out.print("*");
                    printSpace(width - 2);
                    System.out.print("*");
                } else {
                    printSpace(width - 1);
                    System.out.print("*");
                }
                break;
            default:
                // 默认情况下打印空格
                printSpace(width);
        }
    }

    private static void printLine(char c, int length) {
        for (int i = 0; i < length; i++) {
            System.out.print(c);
        }
        System.out.println();
    }

    private static void printSpace(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }
}