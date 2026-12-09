void reverseString(char* s, int sSize) {
    int l=0;
    int b=sSize -1;
    while (l<b)
    {
        char temp=s[l];
        s[l]=s[b];
        s[b]=temp;
        l++;
        b--;
    }
    
}