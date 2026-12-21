class CombinationSum {
    int[] candidates;
    List<Integer> combination;
    List<List<Integer>> result;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        this.candidates = candidates;
        result = new ArrayList<>();
        combination = new ArrayList<>();

        helper(0, 0, target);

        return result;
    }

    void helper(int i, int sum, int target) {
        if (sum == target)
            result.add(new ArrayList<>(combination));

        if (i == candidates.length)
            return;

        helper(i + 1, sum, target);

        int current = candidates[i];

        if (sum + current <= target) {
            combination.add(current);
            helper(i, sum + current, target);
            combination.remove(combination.size() - 1);
        }

        return;
    }
}