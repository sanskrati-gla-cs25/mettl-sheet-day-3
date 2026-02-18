import java.io.*;
import  java.util.*;
class UserMainCode{
public int NthFibonacci(int input1){
int a=0;
        int b=1;
        
        for(int i=2;i<=input1;i++){
           int  temp=a+b;
            a=b;
            b=temp;
        }
        return b;
}}