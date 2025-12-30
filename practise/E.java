class E {

  public static void main(String[] args){
    String str = "-1234";
    int sum = 0;

    for(int i=1; i<str.length(); i++){
      int temp = str.charAt(i) - '0';
      sum = sum * 10 + temp; 
    }

    if(str.charAt(0) == '-'){
      System.out.println(-1 * sum);
    }
    System.out.println(sum);
    System.out.println(((Object) sum).getClass().getSimpleName());
  }

}