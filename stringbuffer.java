public class stringbuffer{
    public static void main(String a[]){
        StringBuffer sb= new StringBuffer("hello");
        sb.append(" world");
        System.out.println(sb);
        sb.insert(5, "java");
        System.out.println(sb);
        sb.replace(0, 5, "Hi");
        System.out.println(sb);
        sb.delete(0, 3);
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        sb.setCharAt(0, 'A');
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.ensureCapacity(50);
        System.out.println(sb.substring(0, 5));
        String str=sb.toString();
        System.out.println(str);
    }
}