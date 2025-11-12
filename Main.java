public class Main {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("a");
        cache.add("b"); 
        cache.add("c");
		System.out.println("Первый элемент (a): " + cache.getFirst());
        System.out.println("Последний элемент (c): " + cache.getLast());
        
        cache.add("d");
		System.out.println("Первый элемент (b): " + cache.getFirst());
        System.out.println("Последний элемент (d): " + cache.getLast());
        
        System.out.println("c " + cache.exists("c"));
        System.out.println("r " + cache.exists("r"));
        
 		System.out.println("index 0 - b: " + cache.getItemByIndex(0));
        System.out.println("2 - d " + cache.getItemByIndex(2));
        System.out.println("4 - null " + cache.getItemByIndex(4));
        
        System.out.println("delete c " + cache.remove("c"));
        System.out.println("delete r " + cache.remove("r"));

		System.out.println("Первый элемент: " + cache.getFirst());
		System.out.println("Второй элемент:  " + cache.getItemByIndex(1));
        System.out.println("Последний элемент " + cache.getLast());
    }
}