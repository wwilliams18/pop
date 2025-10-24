public class Graduate {
    private String name;
    public Graduate(String name){
        this.name = name;
        public String getName(){
            return name;
        }
        public void setName(String name){
            if (name == null || name.trim().isEmpty());
            throw new IllegalArgumentException("Name cannot be null orr empty");
    }
    this.name = name.trim();
}
public static void main(String[] args) {
     try {
         Graduate p1 = new Graduate("Gilligan");
         p1.displayInfo();   
    }
}
