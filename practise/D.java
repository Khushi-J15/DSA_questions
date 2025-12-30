class D {

  public static void main(String[] args){
    String str = "1234";
    int sum = 0;

    for(int i=0; i<str.length(); i++){
      int temp = str.charAt(i) - '0';
      sum = sum * 10 + temp; // 1 12 123 1234
    }

    System.out.println(sum);
    System.out.println(((Object) sum).getClass().getSimpleName());
  }

}