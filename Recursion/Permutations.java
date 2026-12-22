class Permutations {
    int[] numbers;
    boolean[] taken;
    List<Integer> permutations;
    List<List<Integer>> result;

    List<List<Integer>> permute(int[] numbers) {
        this.numbers = numbers;
        taken = new boolean[numbers.length];
        permutations = new ArrayList<>();
        result = new ArrayList<>();

        helper();

        return result;
    }

    void helper() {
        if (permutations.size() == numbers.length) {
            result.add(new ArrayList<>(permutations));
            return;
        }

        for (int i = 0; i < numbers.length; i++) {
            if (!taken[i]) {
                permutations.add(numbers[i]);
                taken[i] = true;
                helper();

                permutations.remove(permutations.size() - 1);
                taken[i] = false;
            }
        }

        return;
    }
}