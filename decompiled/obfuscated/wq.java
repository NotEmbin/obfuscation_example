package obfuscated;// This is the decompiled, obfuscated "Itemstack"

public class wq {
    public int xc;
    public qz ww;

    public wq(qz aa, int cv) {
        this.ww = aa;
        this.xc = cv;
    }

    public qz wv() {
        return this.ww;
    }

    public void rt(int qq) {
        this.xc = qq;
        if (this.xc > 64) {
            this.xc = 64;
        }
    }
}