import java.util.ArrayList;
import java.util.List;

public class CollectionFramework {
    public static void main(String[] args) {
        List<String> tempname = new ArrayList<>();
        tempname.add("hi");
        tempname.add("hello");
        tempname.add("world");
        tempname.add("raw");
        tempname.add("rabate");
        tempname.add("real");
        System.out.println(tempname);

        tempname.remove("hello");
        System.out.println(tempname);

    }
}
