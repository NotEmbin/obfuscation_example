package unobfuscated;// This is the decompiled, unobfuscated code of "ItemStack"

public class ItemStack {
    public int count;
    public Item item;

    public ItemStack(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    public Item getItem() {
        return this.item;
    }

    public void setCount(int newCount) {
        this.count = newCount;
        if (this.count > 64) {
            this.count = 64;
        }
    }
}