package com.yuanyuan.dayone;

import java.util.Scanner;

/**
 * ClassName: Calculator
 * Project: JavaSECode
 * Description:
 *
 * @Author 圆圆
 * @Create 2025/10/26 23:44
 * @Version 1.0
 */
public class Calculator {

    //构造方法
    public Calculator(){
    }

    //加法
    public int add(int a , int b){
        return a+b;
    }

    //减法
    public int subtract(int a , int b){
        return a-b;
    }

    //乘法
    public int multiply(int a , int b){
        return a*b;
    }

    //除法
    public int divided(int a , int b) throws Exception {
        if (b==0){
            throw new Exception("除数不能为零！！！！！！");
        }
        return a/b;
    }


    public static void main(String[] args){

        //创建计算器实例
        Calculator calculator = new Calculator();
        //读取运算数
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入两个数字");
        System.out.print("数字a:");
        int a = scanner.nextInt();
        System.out.print("数字b:");
        int b = scanner.nextInt();
        // 正常运算测试
        System.out.println(a+"+"+b+" = " + calculator.add(a, b));
        System.out.println(a+"-"+b+" = " + calculator.subtract(a, b));
        System.out.println(a+"*"+b+" = " + calculator.multiply(a, b));
        try {
            System.out.println(a+"/"+b+" = " + calculator.divided(a, b));
        } catch (Exception e) {
            // 捕获并处理异常
            System.out.println("除法运算捕获到异常: " + e.getMessage());
        }
    }
}
