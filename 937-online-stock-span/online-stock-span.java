
class StockSpanner {
    Stack<Integer> index;
    ArrayList<Integer> arr;

    public StockSpanner() {
        index = new Stack<>();
        arr = new ArrayList<>();
    }

    public int next(int price) {
        arr.add(price);
        int i = arr.size() - 1;

        while(!index.isEmpty() && arr.get(i) >= arr.get(index.peek())) {
            index.pop();
        }

        int span;

        if(index.isEmpty()) {
            span = i + 1;
        }
        else {
            span = i - index.peek();
        }

        index.push(i);

        return span;
    }
}
