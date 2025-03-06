package jeu.modele.ship;

public abstract class Ship{
    public int size;
    public boolean[][] pos;
    public boolean[] hit;
    public boolean horizontal;
    public int x;
    public int y;


    public Ship(int x, int y, int size, boolean[] hit, boolean horizontal){
        this.size = size;
        this.horizontal = horizontal;

        if (this.isHorizontal){
            for(int i = 0; i < this.size; i++){
                this.pos[x+i][y]=true;
            }
        }
        else{
            for(int i = 0; i < this.size; i++){
                this.pos[x][y+i]=true;
            }
        }
        for(int i = 0; i < this.size; i++){
            this.hit[i]=false;
        }
    }

    public boolean isHorizontal(){
        return this.horizontal;
    }

    //public boolean occupies
    //public boolean[] ship is hit
}
