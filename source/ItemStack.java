// This is the source code of "ItemStack"

public class ItemStack {
    public int count;
    public Item item;

    public ItemStack(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    // get item from stack
    public Item getItem() {
        return this.item;
    }

    public void setCount(int newCount) {
        this.count = newCount;
        if (this.count > Item.MAX_STACK_SIZE) {
            this.count = Item.MAX_STACK_SIZE;
        }
    }
}