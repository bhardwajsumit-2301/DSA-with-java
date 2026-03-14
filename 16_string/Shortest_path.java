public class Shortest_path {
    public static void path(String dir){
        int x=0;
        int y=0;
        for(int i=0;i<dir.length();i++){
            if(dir.charAt(i)== 'N'){
                y=y+1;
            }
            else if(dir.charAt(i)=='S'){
                y=y-1;
            }
            else if(dir.charAt(i)=='W'){
                x=x-1;
            }
            else if(dir.charAt(i)=='E'){
                x=x+1;
            }
        }
        System.out.println("X = " + x + "," + "Y = " + y);


        // shortest_path
        int X = x*x;
        int Y = y*y;

        double shortest_path = Math.sqrt(X + Y);
        System.out.println(shortest_path);

    }
    public static void main(String[] args) {
        String dir="WNEENESENNN";
        path(dir);
    }
}
