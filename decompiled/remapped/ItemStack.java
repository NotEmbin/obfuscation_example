package remapped;// This is the decompiled, remapped version of "ItemStack"

public class ItemStack {
    public int count;
    public Item item;

    public ItemStack(Item p1, int p2) {
        this.item = p1;
        this.count = p2;
    }

    public Item getItem() {
        return this.item;
    }

    public void setCount(int p1) {
        this.count = p1;
        if (this.count > 64) {
            this.count = 64;
        }
    }
}