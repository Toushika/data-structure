package rnd.dev.datastructure.string;

public class StringBuilderLearning {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("hello");
        stringBuilder.append(" world");
        System.out.println(stringBuilder.toString());
//        System.out.println(stringBuilder.substring(0, 8));
//        System.out.println(stringBuilder.reverse());
        stringBuilder.deleteCharAt(3);
        System.out.println(stringBuilder.toString());
        System.out.println(stringBuilder.indexOf("w"));

    }
}
