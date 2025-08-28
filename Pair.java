

/**
 * TODO: ทำให้คลาสนี้เป็น Generic <K, V> ที่สามารถเก็บอ็อบเจกต์ได้ 2 ชนิด
 */
// public class Pair {
//     // TODO: สร้างฟิลด์ private final สำหรับ key และ value
    
//     // TODO: สร้าง Constructor ที่รับ key และ value

//     // TODO: สร้าง Getters สำหรับ key และ value
// }

public class Pair<K, V>{
    private final  K key ;
    private final V value ;

    public Pair(K k, V v){
        this.key = k;
        this.value = v;
    }

    public K getKey(){
        return key;
    }
    
    public V getValue() {
        return value;
    }
    

}