import java.io.*;
import  java.util.*;
class UserMainCode {
public int isPrime(int input1){
 int primecount=0;
for(int i=1;i<=input1;i++){
if(input1%i==0)
primecount++;}
if (primecount==2)
return 2;
else
return 1;
}}