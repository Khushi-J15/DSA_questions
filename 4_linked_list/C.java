import java.util.LinkedList;

class C{
    public static void main(String[] args){
        LinkedList<String> list = new LinkedList<>();

        list.addFirst("khushi");
        list.addFirst("name");
        list.addFirst("my");
        System.out.println(list);

        list.add(2,"is");
        System.out.println(list);
    }
}

// [my, name, khushi]
// [my, name, is, khushi]