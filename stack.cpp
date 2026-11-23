#include <iostream>
using namespace std;
#define Max 100
int stack[Max];
int top = -1;

void push(int x){
    if(top == Max-1)
        cout<<"Overflow";
    else
        stack[++top] = x;
}

int pop(){
    if(top == -1){
        cout<<"Underflow";
        return -1;}
    else{
        return stack[top--];}
}
void display(){
    for(int i =0; i<=top;i++){
        cout<<stack[i]<<" "<<endl;
}
}
int main(){
    push(10);
    push(20);
    push(30);
    pop();
    display();


}
