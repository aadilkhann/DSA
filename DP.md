# 🔸 **Typical Steps when Solving DP Problems:**

1. **Identify** if the problem has:
    - **Overlapping subproblems** (same subproblem is solved multiple times),
    - **Optimal substructure** (the best answer for a problem depends on the best answers of smaller problems).
2. **Define**:
    - What your **states** are (usually the arguments that change).
    - What your **transition/recurrence relation** is (how the answer depends on smaller answers).
3. **Choose** an approach:
    - **Memoization (Top Down)**: Recursive + caching.
    - **Tabulation (Bottom Up)**: Iterative + DP table.
4. **Optimize** (Optional):
    - Reduce space (1D arrays instead of 2D when possible).
    - Greedy approaches in special cases.

| Topic | Why | Notes |
| --- | --- | --- |
| **Fibonacci (Memo + Tabulation)** | Starting point to understand what DP is | Also learn space optimization (O(1)) |
| **0/1 Knapsack** | Teaches how to define states clearly (index, weight) | Foundation for many DP problems |
| **Unbounded Knapsack** | Variation: item can be picked multiple times | Small changes in transition logic |
| **Kadane's Algorithm** | Maximum Subarray Sum in O(N) | Although greedy, it builds your intuition on prefix sums and DP |
| **Longest Common Subsequence (LCS)** | DP on Strings | You’ll later use LCS to derive many other problems (like Edit Distance, etc.) |
| **Longest Increasing Subsequence (LIS)** | DP + Greedy + Binary Search optimization later | Teaches 1D DP first, then you can optimize to O(N log N) |
| **Matrix Chain Multiplication (MCM)** | DP on intervals / partitions | Harder, but teaches recursion on ranges |
| **DP on Grids (Min Cost Path, Unique Paths)** | 2D DP, moving in 4 or 2 directions | Related to BFS sometimes too |
| **DP on Trees** | DP when the structure is a tree, not a line or grid | Like finding diameter, maximum path sums |
| **Other Advanced Topics** | Palindrome DP, Bitmask DP, etc. |  |

---

# 🔸 0/1 Knapsack Family Topics:

| Topic | Relation to Knapsack | Small Explanation |
| --- | --- | --- |
| **Subset Sum Problem** | Direct application of 0/1 Knapsack | Can we pick elements to form a sum = target? |
| **Equal Sum Partition** | Subset Sum where target = totalSum/2 | Partition array into two subsets with equal sum |
| **Count of Subset Sum** | Same as Subset Sum but counting all ways | How many ways to form sum = target |
| **Minimum Subset Sum Difference** | Subset sum, minimize difference between two subsets | Form two subsets such that their sums are as close as possible |
| **Target Sum Problem** | Variation of subset sum with + and - signs | Assign + or - to elements to reach a target |
| **Number of Subsets with Given Difference** | Derivation from Target Sum | Reframe the problem into subset sum logic |

---

### 🔸 Quick Dependency Graph:

```mathematica
0/1 Knapsack
    ↓
Subset Sum
    ↓
Count of Subset Sum
    ↓
Equal Sum Partition
    ↓
Minimum Subset Sum Difference
    ↓
Target Sum
    ↓
Number of Subsets with Given Difference
```

# 🔸 0/1 Knapsack

Given:

- `n` items
- `weights[i]` → weight of the i-th item
- `values[i]` → value of the i-th item
- `W` → max weight the bag can hold

Return:

> Maximum total value you can achieve without exceeding W.
>

---

### 0/1 Knapsack — Intuition

Imagine:

- You have a **bag (knapsack)** that can carry **at most `W` weight**.
- You have `n` **items**.
- Each item has:
    - a **weight**
    - a **value** (profit).

> You have to pick items carefully so that:
>
> - The total weight **does not exceed `W`**.
> - And you **maximize the total value**.

**Why 0/1?**

Because **you either take an item (1)** or **you don’t take it (0)**.

No "half" item allowed!

---

### Code

```java
class Solution {
    static int knapsack(int W, int val[], int wt[]) {
        int n=val.length;
        return solve(W,val,wt,n-1);
    }
    
    static int solve(int W, int val[], int wt[],int n){
         if(n<0 || W==0){
             return 0;
         }

         if(wt[n]<=W){
             int take=val[n] +solve(W-wt[n],val,wt,n-1);
             int notTake=solve(W,val,wt,n-1);

             return Math.max(take,notTake);
         }
         else{
             return solve(W,val,wt,n-1);
         }

    }
    
}
```

---

### Tabulation (Bottom up): Iterative + DP Table

Always make table (matrix) of changing variable, In 0-1 Knapsack n & w are chaining variable.

Create a Matrix of n+1,W+1 size.

Initialize the value according to base case.

eg:  `if(n<0 || W==0) { return 0 }`

then mark the all column where `n==0` & row where `w==0`

```java
int tabSolve(int W, int val[], int wt[],int n){
        int[][] dp=new int[n+1][W+1];

        for (int i=1;i<=n;i++){
            for (int j=1;j<=W;j++){
                if(wt[i-1]<=j){
                    int take=val[i-1] + dp[i-1][j-wt[i-1]];
                    int notTake=dp[i-1][j];
                    dp[i][j]=Math.max(take,notTake);
                }
                else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return 0;
    }
```

---

# 🔸 Subset Sum Problem

### Problem Statement

Given an array of non-negative integers and a value `sum`, determine if **there is a subset** of the array whose elements add up to `sum`.

Return `true` if such a subset exists, otherwise return `false`.

---

### Example

```java
Input: arr = [3, 34, 4, 12, 5, 2], sum = 9
Output: true  // subset [4, 5] or [3, 4, 2]
```

---

### Intuition

This is a **classic Dynamic Programming** problem.

We explore two choices for each element:

1. **Pick it**: subtract it from `sum` and move to next element
2. **Not pick it**: move to next element without subtracting

We continue this recursively until:

- `sum == 0` → ✅ found a valid subset
- `i == n` but `sum != 0` → ❌ no subset found

Use **memoization** to avoid recomputing the same states.

---

### Recursion + Memoization

### Function Signature

```java
solve(arr, sum, i, dp)
```

- `arr`: input array
- `sum`: remaining target
- `i`: current index
- `dp[i][sum]`: stores result of subproblem

### Base Case

- If `i == arr.length`: return `sum == 0`

### Choices

- If `arr[i] ≤ sum`:

  → Try picking or not picking the element

  → `dp[i][sum] = solve(i+1, sum-arr[i]) || solve(i+1, sum)`

- Else:

  → Only option is to skip

  → `dp[i][sum] = solve(i+1, sum)`


---

### Java Code

```java
class Solution {

    static Boolean solve(int arr[], int sum, int i, Boolean[][] dp) {
        if (i == arr.length) {
            return sum == 0;
        }

        if (dp[i][sum] != null) return dp[i][sum];

        if (sum - arr[i] >= 0) {
            return dp[i][sum] = solve(arr, sum - arr[i], i + 1, dp) || solve(arr, sum, i + 1, dp);
        } else {
            return dp[i][sum] = solve(arr, sum, i + 1, dp);
        }
    }

    static Boolean isSubsetSum(int arr[], int sum) {
        Boolean[][] dp = new Boolean[arr.length + 1][sum + 1];
        return solve(arr, sum, 0, dp);
    }
}

```

---

### Time & Space Complexity

| Metric | Value |
| --- | --- |
| Time | `O(n * sum)` |
| Space (Memo) | `O(n * sum)` |
| Recursion Stack | `O(n)` |

---

# 🔸 Partition Equal Subset Sum (Leetcode 416)

### Problem Statement

Given a non-empty array `nums` containing only positive integers, determine if the array can be partitioned into **two subsets** such that the **sum of elements in both subsets is equal**.

---

### Intuition

- If the total sum of elements is **odd**, partitioning into two equal subsets is impossible.
- If total sum is **even**, the problem reduces to checking if there's a **subset with sum = totalSum / 2**.
- This becomes a **classic Subset Sum Problem**.

---

### Approach (Top-Down with Memoization)

1. **Calculate the total sum.**
2. If it's odd → return `false`.
3. Initialize a `dp[n][target + 1]` table to memoize the results.
4. Use recursion with memoization to try including/excluding each element.
5. At each step:
    - Try not taking the element.
    - If element ≤ remaining target → try taking the element.

---

### Code (Java)

```java
class Solution {
    private boolean subSet(int[] arr, int k, int n, int[][] dp) {
        if (k == 0) return true;
        if (n < 0) return false;
        if (dp[n][k] != -1) return dp[n][k] == 1;

        boolean notTake = subSet(arr, k, n - 1, dp);
        boolean take = false;
        if (arr[n] <= k) {
            take = subSet(arr, k - arr[n], n - 1, dp);
        }

        dp[n][k] = (notTake || take) ? 1 : 0;
        return dp[n][k] == 1;
    }

    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;

        if (sum % 2 != 0) return false;

        int[][] dp = new int[nums.length][(sum / 2) + 1];
        for (int i = 0; i < nums.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return subSet(nums, sum / 2, nums.length - 1, dp);
    }
}

```

---

### Time and Space Complexity

- **Time:** `O(n * sum/2)`
- **Space:** `O(n * sum/2)` for memoization table

---

# 🔸 Count of Subsets with Given Sum

### Problem Statement

Given an array `nums` and an integer `target`, count the number of subsets in `nums` whose sum is exactly equal to `target`.

- The array may include **zeroes**.
- Return the total number of valid subsets (not just whether one exists).

---

### Intuition

This is an extension of the **Subset Sum** problem.

- Instead of just checking if a subset exists, we need to **count all possible subsets** that sum to `target`.
- This is a classic **Dynamic Programming** problem.

---

### Special Case: Handling 0s

If the first element is `0` and `target == 0`, then there are **2 ways**: include or exclude 0.

For other values, handle base case accordingly.

---

### Approach (Top-Down with Memoization)

1. Use recursion with two choices for each element:
    - **Take** the element if it's ≤ target.
    - **Not Take** the element.
2. Memoize results using a 2D `dp[n][target+1]` array.
3. Base Case:
    - If `n == 0` and:
        - `target == 0` and `nums[0] == 0` → return 2 (take or not take)
        - `target == 0 || target == nums[0]` → return 1
        - else → return 0

---

### Code (Java)

```java
class Solution {
    public int solve(int[] nums, int target, int n, int[][] dp) {
        if (n == 0) {
            if (target == 0 && nums[0] == 0) return 2; // take or not take
            if (target == 0 || target == nums[0]) return 1;
            return 0;
        }

        if (dp[n][target] != -1) return dp[n][target];

        if (nums[n] <= target) {
            return dp[n][target] = solve(nums, target - nums[n], n - 1, dp)
                                 + solve(nums, target, n - 1, dp);
        } else {
            return dp[n][target] = solve(nums, target, n - 1, dp);
        }
    }

    public int perfectSum(int[] nums, int target) {
        int[][] dp = new int[nums.length][target + 1];
        for (int[] row : dp) Arrays.fill(row, -1);

        return solve(nums, target, nums.length - 1, dp);
    }
}

```

---

### Time and Space Complexity

- **Time:** `O(n * target)`
- **Space:** `O(n * target)` for memoization table

---

# 🔸Minimum Subset Difference

Subset sum, minimize difference between two subsets

Given an array of integers, split it into two subsets S1 and S2 such that:

`minimize ∣sum(S1)−sum(S2)∣`

Every element must belong to either S1 or S2.

---

### Brute Force **Approach**

1. **Recursive Function**:
    - Parameters: Current index, sum of S1, sum of S2.
    - Base Case: If all elements are processed, `return ∣sum(S1)−sum(S2)∣`
    - Recursive Step: For the current element, decide whether to add it to S1 or S2.
2. **Recursive Formula**:

   `minDiff(i,sum1,sum2)=min{minDiff(i+1,sum1+arr[i],sum2),minDiff(i+1,sum1,sum2+arr[i])`


---

### Choice Diagram

```mermaid
flowchart TD
    A[Main: minDifference] --> B["helper(arr, 0, 0, 0, totalSum)"]
    B --> C{index == arr.length?}
    C -->|Yes| D["Return |sum1 - sum2|"]
    C -->|No| E["Current element: arr[index]"]
    E --> F["Option 1: Add to sum1
    helper(index+1, sum1+arr[index], sum2)"]
    E --> G["Option 2: Add to sum2
    helper(index+1, sum1, sum2+arr[index])"]
    F --> H["diff1 = ..."]
    G --> I["diff2 = ..."]
    H --> J["Return min(diff1, diff2)"]
    I --> J
```

---

### **Execution Flow Example (for arr=[1,6,11,5]):**

```mermaid
flowchart TD
    A["helper(0,0,0)"] --> B{index=0?}
    B -->|No| C["Add 1 to sum1 → helper(1,1,0)"]
    B -->|No| D["Add 1 to sum2 → helper(1,0,1)"]
    
    C --> E["Add 6 to sum1 → helper(2,7,0)"]
    C --> F["Add 6 to sum2 → helper(2,1,6)"]
    
    D --> G["Add 6 to sum1 → helper(2,6,1)"]
    D --> H["Add 6 to sum2 → helper(2,0,7)"]
    
    E -->|...continues until| I[Base case]
    F -->|...continues until| I
    G -->|...continues until| I
    H -->|...continues until| I
```

```java
class Solution {
    
    public int solve(int arr[],int i,int sum1,int sum2){
        if(i==arr.length){
            return Math.abs(sum1-sum2);
        }
        
        int left=solve(arr,i+1,sum1+arr[i],sum2);
        int right=solve(arr,i+1,sum1,sum2+arr[i]);
        
        return Math.min(left,right);
    }

    public int minDifference(int arr[]) {
        return solve(arr,0,0,0);
    }
}
```

---

### Optimal **Approach**

The minimum difference occurs when the sums of `S1` and `S2` are as close as possible to each other.

---

# 🔸Count the number of subset with a given difference

Given an array `arr[]` of size `n` and a **target difference** `D`, return the number of **subsets** such that the **difference between the sum of subsets is equal to `D`**.

---

### Example:

```
Input: arr = [1, 1, 2, 3], D = 1
Output: 3
Explanation: The subsets are [1, 1, 2], [1, 2], [1, 3] (with appropriate partitioning).
```

---

### Intuition:

This is a variation of the **subset sum problem**. The idea is:

Let total sum of array = `S`

We want two subsets `S1` and `S2` such that:

```
S1 - S2 = D
S1 + S2 = S
```

Solving both equations:

```
2S1 = D + S  ⇒ S1 = (D + S)/2
```

So the problem reduces to:

**Count the number of subsets with sum = (D + sum(arr)) / 2**

---

### Edge Case:

If `(D + sum) % 2 != 0`, then there's no valid subset → return `0`.

---

### Transition (DP Recurrence):

Let `dp[i][j]` = number of subsets from index `0...i` having sum `j`

**Recurrence**:

```
If arr[i] <= j:
    dp[i][j] = dp[i-1][j] + dp[i-1][j - arr[i]]
Else:
    dp[i][j] = dp[i-1][j]
```

### Java Code (Top-Down):

```java
class Solution {
    int solve(int[] arr,int i,int sum,int[][] dp){
        if(i==arr.length || sum<0){
            if(sum==0) return 1;
            return 0;
        }
        
        if(dp[i][sum]!=0) return dp[i][sum];
        
        int take=solve(arr,i+1,sum-arr[i],dp);
        int notTake=solve(arr,i+1,sum,dp);
        
        return dp[i][sum]=take+notTake;
    }
    int countPartitions(int[] arr, int d) {
        // code here
        int totalSum=0;
        for(int i:arr){
            totalSum+=i;
        }
        
        if((totalSum+d)%2!=0) return 0;
        
        int[][] dp=new int[arr.length+1][totalSum+d];
        
        return solve(arr,0,(totalSum+d)/2,dp);
    }
}
```

---

### Java Code (Tabulation):

```java
public int countSubsetsWithDiff(int[] nums, int diff) {
    int sum = 0;
    for (int num : nums) sum += num;

    if ((sum + diff) % 2 != 0) return 0;

    int target = (sum + diff) / 2;

    return countSubsets(nums, target);
}

private int countSubsets(int[] nums, int target) {
    int n = nums.length;
    int[][] dp = new int[n + 1][target + 1];

    // Initialization: 1 way to make sum 0 — empty set
    for (int i = 0; i <= n; i++) dp[i][0] = 1;

    for (int i = 1; i <= n; i++) {
        for (int j = 0; j <= target; j++) {
            if (nums[i - 1] <= j)
                dp[i][j] = dp[i - 1][j] + dp[i - 1][j - nums[i - 1]];
            else
                dp[i][j] = dp[i - 1][j];
        }
    }

    return dp[n][target];
}

```

---

### Optimizations:

- **Space Optimization**: Can be done using 1D array (`int[] dp = new int[target+1]`)
- If array contains **0s**, they **double the count** (each 0 can be included/excluded)

---

# 🔸Unbounded Knapsack

## Differences vs. 0/1 Knapsack

| Feature | 0/1 Knapsack | Unbounded Knapsack |
| --- | --- | --- |
| Item Use | Only once | Infinite times |
| Transition | `dp[i][j] = max(dp[i-1][j], val[i] + dp[i][j-wt[i]])` | `dp[i][j] = max(dp[i][j], val[i] + dp[i][j - wt[i]])` |
| Examples | Max profit with limited items | Rod Cutting, Coin Change |

---

### Related and Derived Problems

| Problem | Type | Key Idea | Description |
| --- | --- | --- | --- |
| **1. Coin Change (Min Coins)**  LeetCode 322 | Minimize | **Min # of items** to make a target | Use coins (infinite supply) to make amount with fewest coins |
| **2. Coin Change 2 (Count Ways)**  LeetCode 518 | Count Ways | **# of combinations** to make amount | Count how many combinations sum to target |
| **3. Rod Cutting** | Maximize | Cut rod to maximize profit | Cut a rod of length `n` into parts with given prices |
| **4. Integer Break**  LeetCode 343 | Maximize | Split `n` into integers for max product | Break number into sum of at least 2 integers to maximize product |
| **5. Minimum Coins to Make Value** (GFG) | Minimize | Classic min-count variation | Like Coin Change, used in Indian PSU tests |
| **6. Perfect Squares**  LeetCode 279 | Minimize | Use square numbers to sum to `n` | Same as coin change (coin = square number) |
| **7. Combination Sum**  LeetCode 39 | Find All | Return all combinations | Backtracking version, find all combinations that sum to `target` using repetition |
| **8. Minimum Number of Squares** | Minimize | Count fewest perfect squares | Same idea as `Perfect Squares` |
| **9. Unbounded Knapsack (GFG)** | Maximize | Standard template | Maximize profit with unlimited copies of items |
| **10. Target Sum** (Indirect)  LeetCode 494 | Count Ways | Use subset sum techniques | Transforms into subset sum; logic is reusable |

---

### Tip: Transition Table Summary

| Problem | Transition |
| --- | --- |
| Max profit (Unbounded) | `dp[i][j] = max(dp[i-1][j], val[i] + dp[i][j - wt[i]])` |
| Count ways | `dp[i][j] += dp[i][j - coin[i]]` |
| Min coins | `dp[j] = min(dp[j], 1 + dp[j - coin[i]])` |

---

### Problem Statement:

You are given:

- `N` items, each with a **weight** `wt[i]` and a **value** `val[i]`.
- A **knapsack of capacity** `W`.

You need to **maximize the total value** you can put in the knapsack.

**You can take unlimited copies** of each item (i.e., unbounded use).

---

### Java Code (**Memoization**):

```java
static int solve(int val[], int wt[], int cap,int n,int[][] dp){
        if(cap<=0 || n<0){
            return 0;
        }
        
        if(dp[cap][n]!=0) return dp[cap][n];
     
        int take = 0;
        if (wt[n] <= cap) {
            take = val[n] + solve(val, wt, cap - wt[n], n,dp);
        }
        int notTake = solve(val, wt, cap, n - 1,dp);
        return dp[cap][n]=Math.max(take, notTake);
    }
```

### Java Code (Tabulation):

```java
static int knapSack(int val[], int wt[], int W) {
        
        int n=val.length;
        int[][] dp=new int[n+1][W+1];
        

        for (int i=1;i<=n;i++){
            for (int j=1;j<=W;j++){
                if(wt[i-1]<=j){
                    int take=val[i-1] + dp[i][j-wt[i-1]];
                    int notTake=dp[i-1][j];
                    dp[i][j]=Math.max(take,notTake);
                }
                else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][W];
   
    }
```

---

# 🔸Rod Cutting Problem

### Problem Statement:

You are given:

- A **rod of length `N`**.
- An array `prices[]` of size `N`, where `prices[i]` denotes the **price of a rod of length `i + 1`**.

You can cut the rod into any number of pieces (or even keep it whole), but the goal is to **maximize the total revenue** obtained from the pieces.

> You can use any piece length multiple times → this is an Unbounded Knapsack problem.
>

---

### Code

```java
class Solution {
    public int solve(int[] price, int[] rodSize, int len, int n) {
        if (n < 0 || len <= 0) {
            return 0;
        }
        
        // Only take if current rod size fits
        int take = 0;
        if (rodSize[n] <= len) {
            take = price[n] + solve(price, rodSize, len - rodSize[n], n); // n stays
        }
        
        int notTake = solve(price, rodSize, len, n - 1);
        return Math.max(take, notTake);
    }

    public int cutRod(int[] price) {
        int n = price.length;
        int len = n;
        int[] rodSize = new int[n];
        for (int i = 0; i < n; i++) {
            rodSize[i] = i + 1;
        }

        return solve(price, rodSize, len, n - 1);
    }
}

```

---

# 🔸**Coin Change**

### Problem Statement

> You are given an integer array coins[] representing coin denominations and an integer amount.
>
>
> Return the *minimum number of coins* needed to make up the amount.
>
> If that amount cannot be made up by any combination of the coins, return `-1`.
>
> You may assume you have an **infinite number** of each kind of coin.
>

---

### Problem Type

- **Unbounded Knapsack Variant**: You can pick a coin **multiple times**.
- Classic **DP problem**: involves choice diagram and overlapping subproblems.

---

### Approach 1: **Top-Down (Memoization)**

### State:

- `solve(n, amount)`: minimum coins required to make `amount` using coins from `0...n`.

### Recurrence:

```
if (coins[n] <= amount):
    take = 1 + solve(n, amount - coins[n]) // pick same coin again

notTake = solve(n-1, amount) // skip coin

return min(take, notTake)

```

### Base Case:

```
if n == 0:
    if amount % coins[0] == 0 → return amount / coins[0]
    else return INF

```

---

### Java Code (Memoization):

```java
class Solution {
    public int solve(int[] coins, int amount, int n, int[][] dp) {
        if (n == 0) {
            if (amount % coins[0] == 0) return amount / coins[0];
            return (int) 1e9;
        }

        if (dp[n][amount] != -1) return dp[n][amount];

        int take = (int) 1e9;
        if (coins[n] <= amount)
            take = 1 + solve(coins, amount - coins[n], n, dp);

        int notTake = solve(coins, amount, n - 1, dp);

        return dp[n][amount] = Math.min(take, notTake);
    }

    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        int ans = solve(coins, amount, n - 1, dp);
        return ans >= (int) 1e9 ? -1 : ans;
    }
}

```

---

### Approach 2: **Bottom-Up (Tabulation)**

```java
public int coinChange(int[] coins, int amount) {
    int n = coins.length;
    int[][] dp = new int[n][amount + 1];

    for (int a = 0; a <= amount; a++) {
        if (a % coins[0] == 0)
            dp[0][a] = a / coins[0];
        else
            dp[0][a] = (int) 1e9;
    }

    for (int i = 1; i < n; i++) {
        for (int a = 0; a <= amount; a++) {
            int notTake = dp[i - 1][a];
            int take = (int) 1e9;
            if (coins[i] <= a)
                take = 1 + dp[i][a - coins[i]];
            dp[i][a] = Math.min(take, notTake);
        }
    }

    return dp[n - 1][amount] >= (int) 1e9 ? -1 : dp[n - 1][amount];
}

```

---

### Approach 3: **1D Space Optimizedfalse**

```java
public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, (int) 1e9);
    dp[0] = 0; // 0 coins needed to make 0

    for (int coin : coins) {
        for (int a = coin; a <= amount; a++) {
            dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
        }
    }

    return dp[amount] == (int) 1e9 ? -1 : dp[amount];
}

```

---

### NOTE:

If question asks count all combinations of coins to make a given value **sum.**

***Input:***

`*sum = 4, coins[] = [1, 2, 3]*`

***Output:***

`*4*`

***Explanation:***

*There are four solutions: `[1, 1, 1, 1], [1, 1, 2], [2, 2] and [1, 3]`*

Then in that case instead of returning Minimum return sum of take + Not Take as well as make some changes in base case to remove `MAX_VALUE`

---

# 🔸Coin Change 2

### Intuition

This is a **classic variation of the Unbounded Knapsack problem** where:

- You are given coins of certain denominations.
- You can use **each coin unlimited times**.
- You need to **count the number of combinations** (not permutations) to form a given amount.

Key Points:

- **Combination**, not permutation → So, we do not change the order of coins while solving.
- Unbounded → Can pick the same coin again.

---

### Approach

We use **Top-Down Dynamic Programming (Memoization)**.

### State:

- `solve(coins, amount, n)` represents:
    - Number of ways to make `amount` using first `n+1` coins (`0...n` indices).

### Base Case:

- If `n == 0`:
    - Only one type of coin is available.
    - If `amount % coins[0] == 0`, return 1 (can form amount using only this coin).
    - Else, return 0.

### Transition:

- **Take the coin** (if it's less than or equal to current amount):

  → `solve(coins, amount - coins[n], n)`

- **Don't take the coin**:

  → `solve(coins, amount, n - 1)`

- **Total ways = take + notTake**

### Memoization:

- Use `dp[n][amount]` to store results and avoid recomputation.

---

### Code (Top-Down Memoized)

```java
class Solution {
    public int solve(int[] coins, int amount, int n, int[][] dp) {
        // Base Case: Only one coin type available
        if (n == 0) {
            if (amount % coins[0] == 0) return 1;
            return 0;
        }

        if (dp[n][amount] != -1) return dp[n][amount];

        // Option 1: Take the current coin (if possible)
        int take = 0;
        if (coins[n] <= amount)
            take = solve(coins, amount - coins[n], n, dp); // Not reducing n → unlimited coins

        // Option 2: Do not take the coin
        int notTake = solve(coins, amount, n - 1, dp);

        return dp[n][amount] = take + notTake;
    }

    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);

        return solve(coins, amount, n - 1, dp);
    }
}
```

---

# 🔸LCS Pattern Problem

| No. | Problem Name | LeetCode Number / Link | Notes |
| --- | --- | --- | --- |
| 1 | **Longest Common Subsequence (LCS)** | 1143. Longest Common Subsequence | Classic base problem |
| 2 | **Print LCS** | ❌ Not available on LeetCode | Backtrack using DP table |
| 3 | **Shortest Common Supersequence** | 1092. Shortest Common Supersequence | SCS = a + b - LCS |
| 4 | **Print Shortest Common Supersequence** | ❌ Not available on LeetCode | Use LCS for merge |
| 5 | **Min # Insertions & Deletions to Convert A → B** | ❌ Not directly on LeetCode | Insert = m - LCS, Delete = n - LCS |
| 6 | **Largest Repeating Subsequence** | 1062. Longest Repeating Substring *(variant)* | GFG version is LCS with i ≠ j |
| 7 | **Longest Subsequence in A which is Substring in B** | ❌ Not directly available | Subsequence in A, substring in B |
| 8 | **Subsequence Pattern Matching** | 115. Distinct Subsequences | Count if A is a subsequence of B |
| 9 | **Count how many times A appears as Subsequence in B** | 115. Distinct Subsequences | Same as above |
| 10 | **Longest Palindromic Subsequence** | 516. Longest Palindromic Subsequence | LCS of s and reverse(s) |
| 11 | **Longest Palindromic Substring** | 5. Longest Palindromic Substring | Expand Around Center / DP |
| 12 | **Count of Palindromic Substrings** | 647. Palindromic Substrings | Center Expansion |
| 13 | **Minimum Deletions to Make a String Palindrome** | ❌ Not directly available | len(s) - LPS |
| 14 | **Minimum Insertions to Make a String Palindrome** | 1312. Minimum Insertion Steps to Make a String Palindrome | len(s) - LPS |

---

# 🔸Longest Common Subsequence (LCS)

**Problem Statement:**

Given two strings `text1` and `text2`, return the length of their **Longest Common Subsequence** (LCS).

A subsequence is a sequence derived by deleting some characters (possibly none) without changing the order.

---

## Intuition

- If characters match → take `1 + dp[i-1][j-1]`.
- Else → take the maximum between skipping a character from either string: `max(dp[i-1][j], dp[i][j-1])`.

---

## Bottom-Up Dynamic Programming (Tabulation)

| Term | Meaning |
| --- | --- |
| `dp[i][j]` | Length of LCS of `text1[0...i-1]` and `text2[0...j-1]` |

---

## Steps

1. Initialize `dp[][]` of size `(s1+1) x (s2+1)` with 0.
2. Traverse both strings:
    - If `text1[i-1] == text2[j-1]` → `dp[i][j] = 1 + dp[i-1][j-1]`
    - Else → `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`
3. Final answer: `dp[s1][s2]`

---

## Code (Top-Down)

```java
class Solution {
    public int solve(String text1, int s1, String text2, int s2,int[][] dp){

        if(s1<0 || s2<0) return 0;

        if(dp[s1][s2]!=0) return dp[s1][s2];

        if(text1.charAt(s1)==text2.charAt(s2)) return dp[s1][s2]=1 + solve(text1,s1-1,text2,s2-1,dp);

        else{
            return dp[s1][s2]=Math.max(solve(text1, s1 - 1, text2, s2,dp), solve(text1, s1, text2, s2 - 1,dp));
        }
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int s1=text1.length();
        int s2=text2.length();
        int[][] dp = new int[s1+1][s2+1];
        return solve(text1,s1-1,text2,s2-1,dp);
    }
}
```

## Code (Bottom-up)

```java
public int longestCommonSubsequence(String text1, String text2) {
    int s1 = text1.length();
    int s2 = text2.length();
    int[][] dp = new int[s1 + 1][s2 + 1];

    for (int i = 1; i <= s1; i++) {
        for (int j = 1; j <= s2; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    return dp[s1][s2];
}

```

---

## Time & Space Complexity

| Type | Complexity |
| --- | --- |
| Time | O(n × m) |
| Space | O(n × m) |

---

# 🔸 Longest Common Substring

### Problem Statement

Find the length of the **longest common substring** between two strings.

---

### Intuition

Unlike LCS (which allows skipping characters), here **substrings must be contiguous**.

Use a **2D DP table** where `dp[i][j]` stores the length of the longest common substring ending at `text1[i-1]` and `text2[j-1]`.

---

### Approach (Tabulation)

- Initialize a `dp[s1+1][s2+1]` table with `0`.
- Loop from `i = 1 to s1` and `j = 1 to s2`.
- If characters match:

  `dp[i][j] = 1 + dp[i-1][j-1]`

- Else:

  `dp[i][j] = 0`

- Track `maxLen` during updates.

---

### Code (Java)

### Bottom-Up (Tabulation)

```java
public class Solution {
    public int longestCommonSubstring(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(text1, text2, text1.length() - 1, text2.length() - 1, 0, dp);
    }

    public int solve(String s1, String s2, int i, int j, int count, int[][] dp) {
        if (i < 0 || j < 0) return count;

        if (dp[i][j] != -1 && count == 0) return dp[i][j];

        int c1 = count;
        if (s1.charAt(i) == s2.charAt(j)) {
            c1 = solve(s1, s2, i - 1, j - 1, count + 1, dp);
        }

        int c2 = solve(s1, s2, i - 1, j, 0, dp);
        int c3 = solve(s1, s2, i, j - 1, 0, dp);

        int res = Math.max(c1, Math.max(c2, c3));
        if (count == 0) dp[i][j] = res;
        return res;
    }
}

```

### Top-Down

```java
public int longestCommonSubstr(String text1, String text2) {
    int s1 = text1.length(), s2 = text2.length();
    int[][] dp = new int[s1 + 1][s2 + 1];
    int maxLen = 0;

    for (int i = 1; i <= s1; i++) {
        for (int j = 1; j <= s2; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
                maxLen = Math.max(maxLen, dp[i][j]);
            }
        }
    }
    return maxLen;
}

```

---

### Time & Space Complexity

- **Time:** `O(n * m)`
- **Space:** `O(n * m)`

# 🔸Longest Common Substring (Print Version)

### Problem Statement

Return the **actual longest common substring** (not just its length).

---

### Intuition

Track the **ending index** of the longest matching substring while populating the DP table.

---

### Code (Java)

```java
public String longestCommonSubstring(String text1, String text2) {
    int s1 = text1.length(), s2 = text2.length();
    int[][] dp = new int[s1 + 1][s2 + 1];
    int maxLen = 0;
    int endIndex = 0;

    for (int i = 1; i <= s1; i++) {
        for (int j = 1; j <= s2; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];

                if (dp[i][j] > maxLen) {
                    maxLen = dp[i][j];
                    endIndex = i; // current i points to end of substring
                }
            }
        }
    }

    return text1.substring(endIndex - maxLen, endIndex);
}

```

---

### Example

```java
Input: text1 = "abcde", text2 = "abfce"
Output: "abc"

```

---

# 🔸Shortest Common Supersequence (SCS)

### Problem Statement

Find the **shortest string** that has both `text1` and `text2` as subsequences.

---

**Example 1:**

Input: `str1 = "abac", str2 = "cab"`
Output: `"cabac"`
Explanation:
str1 = `"abac"` is a subsequence of `"cabac"` because we can delete the first `"c"`.
str2 = `"cab"` is a subsequence of `"cabac"` because we can delete the last `"ac"`.
The answer provided is the shortest such string that satisfies these properties.

**Example 2:**

Input: str1 = `"aaaaaaaa"`, str2 = `"aaaaaaaa"`
Output: `"aaaaaaaa"`

---

### Intuition

- We want to **merge both strings** but avoid repeating common subsequences.
- The overlapping part is the **LCS**, so we subtract its length from the total.

---

### Formula

**Length of SCS** = `text1.length() + text2.length() - LCS(text1, text2)`

---

### Approach (Tabulation for LCS)

- Build LCS DP table first.
- Use formula to compute SCS.

---

### Code (Java)

### Top-Down (Memoization)

```java
public class Solution {
    public int shortestCommonSupersequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for (int[] row : dp) Arrays.fill(row, -1);

        int lcs = lcsMemo(text1, text2, text1.length() - 1, text2.length() - 1, dp);
        return text1.length() + text2.length() - lcs;
    }

    public int lcsMemo(String s1, String s2, int i, int j, int[][] dp) {
        if (i < 0 || j < 0) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        if (s1.charAt(i) == s2.charAt(j)) {
            return dp[i][j] = 1 + lcsMemo(s1, s2, i - 1, j - 1, dp);
        } else {
            return dp[i][j] = Math.max(
                lcsMemo(s1, s2, i - 1, j, dp),
                lcsMemo(s1, s2, i, j - 1, dp)
            );
        }
    }
}

```

### Bottom-Up (Tabulation)

```java
public static int shortestCommonSupersequence(String text1, String text2) {
    int s1 = text1.length(), s2 = text2.length();
    int[][] dp = new int[s1 + 1][s2 + 1];

    for (int i = 1; i <= s1; i++) {
        for (int j = 1; j <= s2; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    return s1 + s2 - dp[s1][s2];
}

```

---

# 🔸Shortest Common Supersequence (Print Version)

### Problem Statement

Return the **actual shortest common supersequence string**.

---

### Intuition

- First compute the **LCS**.
- Use two pointers to **merge both strings**, inserting non-matching characters when necessary.

---

### Code (Java)

```java
public String shortestCommonSupersequence(String text1, String text2) {
    int n = text1.length(), m = text2.length();
    int[][] dp = new int[n + 1][m + 1];

    // Step 1: Compute LCS DP table
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= m; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    // Step 2: Backtrack to build SCS
    StringBuilder scs = new StringBuilder();
    int i = n, j = m;

    while (i > 0 && j > 0) {
        if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
            scs.append(text1.charAt(i - 1));
            i--; j--;
        } else if (dp[i - 1][j] > dp[i][j - 1]) {
            scs.append(text1.charAt(i - 1));
            i--;
        } else {
            scs.append(text2.charAt(j - 1));
            j--;
        }
    }

    // Append remaining characters
    while (i > 0) scs.append(text1.charAt(i-- - 1));
    while (j > 0) scs.append(text2.charAt(j-- - 1));

    return scs.reverse().toString();
}

```

---

### Example

```java
Input: text1 = "abac", text2 = "cab"
Output: "cabac"

```

---

# 🔸Delete Operation for Two Strings

### Problem Statement

Given two strings `word1` and `word2`, return the **minimum number of steps** required to make them the same, where in each step you can **delete exactly one character** from either string.

---

### Intuition

To make both strings equal with the **minimum number of deletions**, we should **retain the common part** of the strings as much as possible.

This common part is the **Longest Common Subsequence (LCS)**.

> Total deletions needed = `(len(word1) - LCS) + (len(word2) - LCS)`
>
>
> Which simplifies to:
>
> `Total = len(word1) + len(word2) - 2 * LCS`
>

---

### Approach (Tabulation)

- Use a 2D `dp[i][j]` array to store the length of the LCS for `word1[0...i-1]` and `word2[0...j-1]`.
- Compare each character of `word1` with each character of `word2`.
- If characters match, extend the LCS.
- If they don't, carry forward the max LCS so far.
- After filling `dp`, compute deletions using the formula.

---

### Code (Java)

```java
class Solution {
    public int minDistance(String text1, String text2) {
        int s1 = text1.length();
        int s2 = text2.length();
        int[][] dp = new int[s1 + 1][s2 + 1];

        for (int i = 1; i <= s1; i++) {
            for (int j = 1; j <= s2; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return s1 + s2 - 2 * dp[s1][s2];
    }
}

```

---

### Java Code – Top Down (Memoization)

```java
class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int lcsLen = solve(word1, word1.length() - 1, word2, word2.length() - 1, dp);
        return word1.length() + word2.length() - 2 * lcsLen;
    }

    private int solve(String s1, int i, String s2, int j, int[][] dp) {
        if (i < 0 || j < 0) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        if (s1.charAt(i) == s2.charAt(j)) {
            dp[i][j] = 1 + solve(s1, i - 1, s2, j - 1, dp);
        } else {
            dp[i][j] = Math.max(
                solve(s1, i - 1, s2, j, dp),
                solve(s1, i, s2, j - 1, dp)
            );
        }

        return dp[i][j];
    }
}
```

---

# 🔸Longest Palindromic Subsequence (LCS-based)

## Problem Statement

Given a string `s`, find the length of the longest subsequence of `s` that is also a palindrome.

---

## Intuition

- A **palindromic subsequence** is a sequence that reads the same forward and backward.
- If we **reverse** the string and compute the **LCS (Longest Common Subsequence)** between the original and reversed strings, the result will be the **Longest Palindromic Subsequence**.
- Why? Because a palindrome is symmetric, and its reverse will share a common subsequence of the same length.

---

## Approach

Let:

- `s = original string`
- `rev = reversed string`
- Compute `LCS(s, rev)`

---

## Top-Down (Memoization)

```java
class Solution {
    public int longestPalindromeSubseq(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int[][] dp = new int[s.length()][s.length()];
        for (int[] row : dp) Arrays.fill(row, -1);
        return lcs(s, rev, s.length() - 1, s.length() - 1, dp);
    }

    private int lcs(String s, String rev, int i, int j, int[][] dp) {
        if (i < 0 || j < 0) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        if (s.charAt(i) == rev.charAt(j)) {
            return dp[i][j] = 1 + lcs(s, rev, i - 1, j - 1, dp);
        } else {
            return dp[i][j] = Math.max(
                lcs(s, rev, i - 1, j, dp),
                lcs(s, rev, i, j - 1, dp)
            );
        }
    }
}

```

---

## Bottom-Up (Tabulation)

```java
class Solution {
    public int longestPalindromeSubseq(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == rev.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][n];
    }
}

```

---

## Important Note

- This works only for **subsequences**, not substrings.
- Do **not** use this approach for **Longest Palindromic Substring**, as substrings require contiguity.

---

# 🔸Minimum Number of Deletions to Make a String Palindrome

## Problem Statement

Given a string `s`, return the **minimum number of deletions** needed to make the string a **palindrome**.

---

## Intuition

- A **palindrome** reads the same forward and backward.
- If we find the **Longest Palindromic Subsequence (LPS)** in the string, the remaining characters must be **deleted**.
- So, the minimum deletions =

  🟰 Total characters - Length of LPS


---

## Approach

- Compute the **Longest Palindromic Subsequence (LPS)** using **LCS**.
- LPS can be found by computing the **LCS of the string and its reverse**.

---

## Code (Bottom-Up DP)

```java
class Solution {
    static int minDeletions(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == rev.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return n - dp[n][n]; // Minimum deletions = Total chars - LPS
    }
}

```

---

# 🔸Minimum Insertions and Deletions to Make Two Strings Equal

## Problem Statement

Given two strings `str1` and `str2`, find the **minimum number of insertions and deletions** required to convert `str1` into `str2`.

---

## Intuition

- To transform one string into another using only **insertions and deletions**, the **Longest Common Subsequence (LCS)** becomes the key.
- The characters **common** in both strings (i.e., LCS) don't need any change.
- Characters **not in the LCS** need to be either **deleted from str1** or **inserted into str1** to match str2.

---

## Approach

1. Find the **Longest Common Subsequence (LCS)** of `str1` and `str2`.
2. Then:
    - **Deletions** = `str1.length() - LCS`
    - **Insertions** = `str2.length() - LCS`

---

## Code (Bottom-Up DP)

```java
class Solution {
    static int minOperations(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n + 1][m + 1];

        // LCS calculation
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        int lcs = dp[n][m];
        int deletions = n - lcs;
        int insertions = m - lcs;

        return insertions + deletions;
    }
}
```

---

# 🔸Longest Repeating Subsequence

### Intuition

This problem is a variation of **Longest Common Subsequence (LCS)**, where:

- We compare the string with itself.
- But **we must ensure the same indices are not reused**, i.e., `i != j`.

So, we're finding the **LCS of the string with itself** such that:

- `str[i] == str[j]`
- `i != j`

---

### Bottom-Up Dynamic Programming (Tabulation)

| Term | Meaning |
| --- | --- |
| `dp[i][j]` | Length of LCS for `str[0...i-1]` and `str[0...j-1]` |

---

### Steps

1. Create a 2D `dp` array of size `(n+1) x (n+1)` and initialize with 0.
2. Traverse the string in nested loops:
    - If `str[i-1] == str[j-1]` and `i != j`:

      `dp[i][j] = 1 + dp[i-1][j-1]`

    - Else:

      `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`

3. Answer will be in `dp[n][n]`.

---

### Code (Java)

```java
public int LongestRepeatingSubsequence(String str) {
    int n = str.length();
    int[][] dp = new int[n + 1][n + 1];

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {
            if (str.charAt(i - 1) == str.charAt(j - 1) && i != j) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    return dp[n][n];
}

```

---

# 🔸 Edit Distance (Leetcode 72)

## Problem Statement

Given two strings `word1` and `word2`, return the minimum number of operations required to convert `word1` into `word2`.

Allowed operations:

1. Insert a character
2. Delete a character
3. Replace a character

---

## Examples

### Example 1

**Input:**

word1 = `"horse"`, word2 = `"ros"`

**Output:** 3

**Explanation:**

- horse → rorse (replace 'h' with 'r')
- rorse → rose (delete 'r')
- rose → ros (delete 'e')

---

### Example 2

**Input:**

word1 = `"intention"`, word2 = `"execution"`

**Output:** 5

**Explanation:**

- intention → inention (delete 't')
- inention → enention (replace 'i' with 'e')
- enention → exention (replace 'n' with 'x')
- exention → exection (replace 'n' with 'c')
- exection → execution (insert 'u')

---

## Recurrence Relation

If characters match:

```
dp[i][j] = dp[i-1][j-1]
```

If characters do not match:

```
dp[i][j] = 1 + min(
    dp[i-1][j-1], // Replace
    dp[i-1][j],   // Delete
    dp[i][j-1]    // Insert
)
```

Base cases:

```
dp[0][j] = j   // word1 is empty → insert all of word2
dp[i][0] = i   // word2 is empty → delete all of word1
```

---

## Top-Down Recursive Form

```java
if n < 0 return m + 1
if m < 0 return n + 1

if word1[n] == word2[m]
    return solve(n-1, m-1)
else
    return 1 + min(
        solve(n-1, m-1), // Replace
        solve(n-1, m),   // Delete
        solve(n, m-1)    // Insert
    )
```

---

## Bottom-Up DP Form

1. Create a table `dp[n+1][m+1]`.
2. Fill base cases (first row and first column).
3. Iterate over both strings and apply recurrence.
4. Final answer is `dp[n][m]`.

---

# 🔸 Distinct Subsequences (Leetcode 115)

## Problem Statement

Given two strings `text1` and `text2`, return the number of distinct subsequences of `text1` which equals `text2`.

- A **subsequence** of a string is a new string generated from the original string by deleting some (can be none) characters without changing the relative order of the remaining characters.

---

## Examples

### Example 1

**Input:**

text1 = "rabbbit", text2 = "rabbit"

**Output:** 3

**Explanation:**

The 3 distinct subsequences of text1 that equal text2 are:

1. **r**a**b**b**b**it → "rabbit"
2. r**a**b**bb**it → "rabbit"
3. ra**bb**bit → "rabbit"

---

### Example 2

**Input:**

text1 = "babgbag", text2 = "bag"

**Output:** 5

**Explanation:**

The 5 distinct subsequences of text1 that equal text2 are:

1. **b**a**g**b**g**a**g → "bag"
2. b**a**b**g**b**g**a**g → "bag"
3. b**a**b**g**b**g**a**g → "bag"
4. b**a**b**g**b**g**a**g → "bag"
5. b**a**b**g**b**g**a**g → "bag"

---

## Recurrence Relation

Let `dp[i][j]` = number of distinct subsequences in `text1[0..i]` that equal `text2[0..j]`.

- If characters match (`text1[i] == text2[j]`):

```
dp[i][j] = dp[i-1][j-1] + dp[i-1][j]
```

- If characters do not match (`text1[i] != text2[j]`):

```
dp[i][j] = dp[i-1][j]
```

Base cases:

- `dp[i][0] = 1` → empty text2 is a subsequence of any prefix of text1
- `dp[0][j] = 0` → non-empty text2 cannot be formed from empty text1

---

## Top-Down Recursive Form

```java
if s2 < 0 return 1    // text2 exhausted
if s1 < 0 return 0    // text1 exhausted

if dp[s1][s2] != -1 return dp[s1][s2]

if text1[s1] == text2[s2]
    dp[s1][s2] = solve(s1-1, s2-1) + solve(s1-1, s2)
else
    dp[s1][s2] = solve(s1-1, s2)

return dp[s1][s2]
```

---

# 🔸Matrix Chain Multiplication (MCM) – Table of Contents

| # | Problem Title | Notes |
| --- | --- | --- |
| 1 | Matrix Chain Multiplication (Basic) | 🔹 Find minimum cost of matrix multiplication |
| 2 | Print Optimal Parenthesization of MCM | 🔹 Recover parenthesized expression from MCM |
| 3 | Boolean Parenthesization (Evaluate Expression to True) | 🔹 Count ways to evaluate exp to `True` |
| 4 | Min/Max Value of an Expression | 🔹 Compute min/max value from arithmetic exp |
| 5 | Palindrome Partitioning | 🔹 Minimum cuts to partition string into palindromes |
| 6 | Scramble String | 🔹 Check if one string is scramble of another |
| 7 | Egg Dropping Puzzle | 🔹 Find minimum trials to find critical floor |
| 8 | Burst Balloons | 🔹 Max coins from bursting balloons (LC 312) |
| 9 | Evaluate Expression to False | 🔹 Variation of Boolean Parenthesization |
| 10 | Min Cost to Cut a Rod | 🔹 Cut the rod into pieces with cost |
| 11 | Minimum Score Triangulation of Polygon | 🔹 Split polygon into triangles to minimize score |
| 12 | Optimal BST Construction | 🔹 Construct BST to minimize search cost |

---

# 🔸Matrix Chain Multiplication (Basic)

### Problem Statement

Given a sequence of matrices, find the **minimum number of scalar multiplications** needed to multiply the matrices together.

We are **not multiplying the matrices**, we are only determining the **optimal parenthesization**.

> Matrix multiplication is associative: (AB)C = A(BC), but the number of operations may differ.
>

---

### Input

An array `arr[]` of size `n`, where the `i-th` matrix has dimensions:

```
Matrix M_i = arr[i-1] x arr[i]
```

So, for `n = 4`, and `arr = [10, 20, 30, 40]`:

- Matrix A = 10x20
- Matrix B = 20x30
- Matrix C = 30x40

---

### Goal

Find the minimum cost (scalar multiplications) to compute:

```
A × B × C
```

---

### Intuition

Multiplying matrix A of size `p x q` with matrix B of size `q x r` costs `p * q * r` operations.

Since matrix multiplication is associative, the order of operations impacts the cost — we must choose the **best order to parenthesize**.

---

### Approach

### Recursion

Define a function `f(i, j)`:

- Represents the minimum cost to multiply matrices from index `i` to `j` (1-based).
- Try all `k` from `i` to `j-1` and partition the problem.

```java
int f(int i, int j) {
    if (i == j) return 0;

    int min = Integer.MAX_VALUE;
    for (int k = i; k < j; k++) {
        int cost = f(i, k) + f(k + 1, j) + arr[i-1] * arr[k] * arr[j];
        min = Math.min(min, cost);
    }
    return min;
}
```

---

### Time & Space Complexity

- **Time Complexity**: `O(n^3)`

  Due to three nested loops in the tabulation approach.

- **Space Complexity**: `O(n^2)`

  For the `dp[][]` array.


---

### Example

```
arr = [40, 20, 30, 10, 30]

Matrix dimensions:
A = 40x20, B = 20x30, C = 30x10, D = 10x30

Optimal parenthesization: ((AB)(CD))
Min operations = 26000

```

---

### Visualization (Mermaid Diagram)

```mermaid
graph TD
    A[Matrix A: 40x20]
    B[Matrix B: 20x30]
    C[Matrix C: 30x10]
    D[Matrix D: 10x30]

    A --> AB
    B --> AB
    C --> CD
    D --> CD
    AB --> ABCD
    CD --> ABCD

```

---

### Java Code

### Memoization (Top-Down)

```java
public class MCM {

    static int[][] dp;

    static int matrixChainMemo(int[] arr, int i, int j) {
        if (i == j) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cost = matrixChainMemo(arr, i, k) + matrixChainMemo(arr, k + 1, j)
                    + arr[i - 1] * arr[k] * arr[j];
            min = Math.min(min, cost);
        }
        return dp[i][j] = min;
    }

    public static void main(String[] args) {
        int[] arr = {40, 20, 30, 10, 30};
        int n = arr.length;
        dp = new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        System.out.println("Minimum Multiplications: " + matrixChainMemo(arr, 1, n - 1));
    }
}

```

---

### Tabulation (Bottom-Up)

```java
public class MCMTabulation {

    public static int matrixChainOrder(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n][n];

        for (int len = 2; len < n; len++) {
            for (int i = 1; i < n - len + 1; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[1][n - 1];
    }

    public static void main(String[] args) {
        int[] arr = {40, 20, 30, 10, 30};
        System.out.println("Minimum Multiplications: " + matrixChainOrder(arr));
    }
}

```

---

# 🔸Palindrome Partitioning

### Problem Statement

Given a string `s`, partition it into the **minimum number of cuts** such that **each substring** is a **palindrome**.

> Return the minimum number of cuts required.
>

---

### Example

```
Input:  s = "aab"
Output: 1
Explanation: "aa" | "b" → only 1 cut needed

Input:  s = "a"
Output: 0

```

---

### Intuition

We need to partition the string such that:

- Each part is a **palindrome**
- The **total number of cuts** is **minimized**

This is a **variation of Matrix Chain Multiplication (MCM)**:

- Choose a partition point `k`
- Recursively solve left and right parts
- Take the **minimum cuts** possible

---

### Approach

### 1. Base Case:

If the string is already a **palindrome**, no cuts needed.

### 2. Recursion:

Try **every partition** and recursively solve:

```java
minCuts = 1 + f(i, k) + f(k+1, j)

```

### 3. Palindrome Check:

Use a helper function `isPalindrome(s, i, j)` to validate substrings.

### 4. Memoization:

Store results in a `dp[i][j]` table to avoid recomputation.

### 5. Tabulation:

Can also be solved in bottom-up DP fashion with a 1D dp array.

---

### Time & Space Complexity

- **Time Complexity**: `O(n^3)` (with simple memoization)
- **Space Complexity**: `O(n^2)` (for dp and palindrome table)

Can be optimized to `O(n^2)` with precomputed palindrome lookups.

---

### Java Code (Memoization)

```java
public class PalindromePartitioning {

    static int[][] dp;

    // Check if substring s[i..j] is a palindrome
    public static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    // Recursive function with memoization
    public static int minCuts(String s, int i, int j) {
        if (i >= j || isPalindrome(s, i, j)) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            if (isPalindrome(s, i, k)) {
                int right = minCuts(s, k + 1, j);
                int temp = 1 + right;
                min = Math.min(min, temp);
            }
        }

        return dp[i][j] = min;
    }

    public static int palindromicPartition(String s) {
        int n = s.length();
        dp = new int[n][n];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return minCuts(s, 0, n - 1);
    }

    public static void main(String[] args) {
        String s = "aab";
        System.out.println("Minimum cuts needed: " + palindromicPartition(s));
    }
}

```

---

### Java Code (Memoization) Gave TLE

```java
class Solution {
    static int[][] dp;
    
    public static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
    
    static int solve(String s,int i,int j){
        //base case
        if(i==j) return 0;
        //palindrome check
        if(isPalindrome(s,i,j)) return 0;
        //Memoize
        if(dp[i][j]!=-1) return dp[i][j];
        // logic
        int ans=Integer.MAX_VALUE;
        
        for(int k=i;k<j;k++){
            int temp= 1 + solve(s,i,k) + solve(s,k+1,j);
            ans=Math.min(ans,temp);
        }
        return dp[i][j]=ans;
    }
    static int palPartition(String s) {
        // code here
        int n=s.length();
        dp = new int[n][n];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(s,0,n-1);
    }
}
```

### Optimized Recursive Code (Improved 2nd approach)Scrambled String (Leetcode 87)

```java
static int solve(String s, int i, int j) {
    // base case
    if (i >= j) return 0;
    if (isPalindrome(s, i, j)) return 0;

    // memoize
    if (dp[i][j] != -1) return dp[i][j];

    int ans = Integer.MAX_VALUE;

    for (int k = i; k < j; k++) {
        int left = (dp[i][k] != -1) ? dp[i][k] : solve(s, i, k);
        int right = (dp[k+1][j] != -1) ? dp[k+1][j] : solve(s, k+1, j);

        dp[i][k] = left;
        dp[k+1][j] = right;

        int temp = 1 + left + right;
        ans = Math.min(ans, temp);
    }

    return dp[i][j] = ans;
}
```

---

# 🔸 Scrambled String (Leetcode 87)

### Problem Statement

You are given two strings `s1` and `s2` of the same length.

A string `s2` is a **scrambled version** of `s1` if it can be formed by recursively **partitioning** `s1` into two **non-empty substrings** and **swapping them** any number of times.

Return `true` if `s2` is a scrambled string of `s1`.

---

### Example

```
Input: s1 = "great", s2 = "rgeat"
Output: true

Explanation:
great → (gr)(eat)
→ (gr)(e)(at) → swap (gr)(e)(at) → (rg)(e)(at)
→ combine → rgeat
```

---

### Intuition

This is a **recursive problem** involving:

- Breaking the string into two parts
- Trying both **swapped** and **non-swapped** combinations
- Checking if substrings match recursively

Use **memoization** to avoid recomputation on overlapping subproblems.

---

### Base Cases

1. If `s1.equals(s2)` → return `true`
2. If `s1.length() != s2.length()` → return `false`
3. If the **sorted characters** of both strings don't match → return `false` (pruning unnecessary recursion)

---

### Recursive Approach

For every possible `i` (from `1` to `n-1`), split both strings at `i` and check:

### Case 1: No swap

- s1[0...i] == s2[0...i]
- s1[i...n] == s2[i...n]

### Case 2: Swapped

- s1[0...i] == s2[n-i...n]
- s1[i...n] == s2[0...n-i]

If any of these combinations returns `true`, we return `true`.

---

### Java Code (with Memoization)

```java
class Solution {
    Map<String, Boolean> dp = new HashMap<>();

    public boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) return true;
        if (s1.length() != s2.length()) return false;

        String key = s1 + "_" + s2;
        if (dp.containsKey(key)) return dp.get(key);

        // Optimization: if character frequency mismatches, return false
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        if (!Arrays.equals(c1, c2)) {
            dp.put(key, false);
            return false;
        }

        int n = s1.length();
        for (int i = 1; i < n; i++) {
            // No swap case
            if (
                isScramble(s1.substring(0, i), s2.substring(0, i)) &&
                isScramble(s1.substring(i), s2.substring(i))
            ) {
                dp.put(key, true);
                return true;
            }

            // Swap case
            if (
                isScramble(s1.substring(0, i), s2.substring(n - i)) &&
                isScramble(s1.substring(i), s2.substring(0, n - i))
            ) {
                dp.put(key, true);
                return true;
            }
        }

        dp.put(key, false);
        return false;
    }
}
```

---

### Time & Space Complexity

| Complexity | Explanation |
| --- | --- |
| `O(n^4)` | `n^2` states × `n` splits × `O(n)` substring operations |
| `O(n^2)` | Memoization map stores up to `n^2` pairs |

---

# 🔸Leetcode 887: Super Egg Drop

### Problem Statement

You are given `K` eggs and a building with `N` floors. You want to determine the **minimum number of moves required in the worst-case** to figure out **the critical floor** — the highest floor from which an egg can be dropped without breaking.

### Constraints:

- You can drop an egg from any floor.
- If the egg breaks, it can't be used again.
- If the egg doesn't break, you can reuse it.
- You must **minimize the number of moves** in the **worst-case** scenario.

---

## Brute Force Approach (Top-Down with Memoization)

### Intuition:

Try dropping an egg from every floor `i = 1 to N`, and compute:

- If the egg **breaks**, we solve the problem with `K - 1` eggs and `i - 1` floors.
- If it **doesn't break**, we solve with `K` eggs and `N - i` floors.

We take the worst of these two scenarios (since we want to minimize worst case), and repeat this for every floor. Choose the minimum of all such attempts.

---

### Recurrence Relation

```
minMoves(K, N) =
    min over i from 1 to N:
        1 + max(
            minMoves(K-1, i-1),  // egg breaks
            minMoves(K, N-i)     // egg doesn't break
        )

```

---

### Java Code (Brute Force with Memoization)

```java
class Solution {
    public int superEggDrop(int K, int N) {
        int[][] dp = new int[K + 1][N + 1];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(K, N, dp);
    }

    public int solve(int k, int n, int[][] dp) {
        if (n == 0 || n == 1) return n;
        if (k == 1) return n;

        if (dp[k][n] != -1) return dp[k][n];

        int minMoves = Integer.MAX_VALUE;

        for (int i = 1; i <= n; i++) {
            int breakEgg = solve(k - 1, i - 1, dp);
            int notBreakEgg = solve(k, n - i, dp);
            int worst = 1 + Math.max(breakEgg, notBreakEgg);
            minMoves = Math.min(minMoves, worst);
        }

        return dp[k][n] = minMoves;
    }
}

```

---

### Time Complexity

- *O(K \ N²)*→ Will get **TLE** for large values of `N` (like 10³)

---

## Optimized Approach – Binary Search Optimization

### Intuition:

In the recurrence:

```
1 + max(f(k - 1, x - 1), f(k, n - x))

```

- As `x` increases:
    - `f(k - 1, x - 1)` (egg breaks) **increases**
    - `f(k, n - x)` (egg survives) **decreases**

**V-Shaped Pattern** ➝ So apply **Binary Search** to find the minimum of the maximum values.

---

### Java Code (Optimized with Binary Search)

```java
class Solution {
    public int superEggDrop(int K, int N) {
        int[][] dp = new int[K + 1][N + 1];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(K, N, dp);
    }

    private int solve(int k, int n, int[][] dp) {
        if (n == 0 || n == 1) return n;
        if (k == 1) return n;
        if (dp[k][n] != -1) return dp[k][n];

        int low = 1, high = n;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = (low + high) / 2;

            int breakEgg = solve(k - 1, mid - 1, dp);    // Egg breaks
            int notBreak = solve(k, n - mid, dp);        // Egg survives

            int temp = 1 + Math.max(breakEgg, notBreak);
            ans = Math.min(ans, temp);

            if (breakEgg > notBreak) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return dp[k][n] = ans;
    }
}

```

---

### Time Complexity

- *O(K \ N \* log N)** — Efficient for all constraints

---

### Dry Run Example

### Input:

```
K = 2, N = 6

```

Try dropping from floor 3:

- Egg breaks → need to check floors 1,2 → 1 egg → `f(1,2)`
- Egg survives → check floors 4,5,6 → 2 eggs → `f(2,3)`
  Take worst of both, and try other mid values similarly. Binary search optimizes it!

---

# 🔸DP on Trees

| Topic | Description |
| --- | --- |
| Diameter of a Binary Tree | Longest path between any two nodes |
| Maximum Path Sum (Any to Any) | Includes negative values, think in terms of returning path vs complete answer |
| Minimum Path from Leaf to Leaf | Consider only leaf-to-leaf paths, similar to max path but constraints differ |
| Diameter of N-ary Tree | Extension of binary tree diameter to trees with multiple children |

---

### **Recommended Additions**

| Question | Why Add It? |
| --- | --- |
| 🔹 **Max Sum of Non-Adjacent Nodes** | Classic DP on Trees — same as House Robber III |
| 🔹 **Path Sum (Root to Leaf with target)** | Helps with prefix-sum and path tracking |
| 🔹 **Count All Paths With Sum K** | Involves tracking all prefix sums, introduces memoization with maps |
| 🔹 **Delete and Earn (Leetcode 740)** | Tree DP in disguised 1D — helps understand optimal take/skip pattern |
| 🔹 **Tree DP - Longest ZigZag Path** | Strengthens state maintenance and directional recursion |
| 🔹 **Find All Root-to-Leaf Paths** | Covers DFS-style traversal and backtracking in recursion |

---

### Final Suggestion

- **Dynamic Programming on Trees with Tree Flattening (Euler Tour + BIT/Segment Tree)** (Advanced)
- **Rerooting DP** (e.g., sum of distances in a tree)

---

# 🔸Diameter of a Binary Tree

### Problem Statement:

Given the root of a binary tree, return the **length of the diameter** of the tree.
The **diameter** is defined as the **number of edges** on the longest path between any two nodes in the tree.

---

### Intuition:

To find the diameter:

- The longest path **may or may not pass through the root**.
- For any node, the **longest path** through it is:

    ```
    left subtree height + right subtree height
    ```

- So we traverse each node, calculate left and right subtree heights, and update the diameter.

> ⛔ Do not include +1 for the current node, since diameter is based on edges, not nodes.
>

---

### Approach:

- Use **post-order traversal** to compute the height of left and right subtree.
- At each node, calculate `leftHeight + rightHeight` and update the `diameter`.
- Return the height (`1 + max(left, right)`) to the parent call.

---

### Mermaid Diagram (Recursion Tree)

```
    1
   / \
  2   3
 / \
4   5

Recursion Call Structure:

solve(1)
├─ solve(2)
│  ├─ solve(4) -> 0
│  └─ solve(5) -> 0
│     → diameter = max(0, 0)
│     → return 1
└─ solve(3) -> 0

diameter = max(leftHeight + rightHeight) at every node
```

```mermaid
graph TD
    A["solve(1)"]
    A --> B["solve(2)"]
    A --> C["solve(3)"]
    B --> D["solve(4)"]
    B --> E["solve(5)"]
    D --> F["solve(null) = 0"]
    D --> G["solve(null) = 0"]
    E --> H["solve(null) = 0"]
    E --> I["solve(null) = 0"]
    C --> J["solve(null) = 0"]
    C --> K["solve(null) = 0"]

```

---

### Code (Java):

```java
class Solution {
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;

        int left = height(node.left);
        int right = height(node.right);

        // update diameter: number of edges between deepest left and right
        diameter = Math.max(diameter, left + right);

        // return height to parent
        return 1 + Math.max(left, right);
    }
}
```

---

### Dry Run Example:

Input:

```java
    1
   / \
  2   3
 / \
4   5
```

- `height(4)` and `height(5)` = 1
- At node 2: left = 1, right = 1 → `diameter = max(0, 2) = 2`
- At node 1: left = 2, right = 1 → `diameter = max(2, 3) = 3`

Final Answer = **3 edges** (`4 -> 2 -> 1 -> 3`)

---

### Time & Space Complexity:

| Complexity | Value |
| --- | --- |
| Time | `O(N)` – Visit every node once |
| Space | `O(H)` – Recursion stack (H = height of tree) |

---

# 🔸Binary Tree Maximum Path Sum

### Problem Statement:

> Given the root of a binary tree, return the maximum path sum of any path.
A path is defined as any sequence of nodes from some starting node to any node in the tree along the parent-child connections. The path must contain at least one node and does not need to go through the root.
>

---

### Intuition:

This is a **Tree DP** problem.

At every node, the maximum path **through the node** is:

```
leftPathSum + node.val + rightPathSum
```

But when **returning to the parent**, we can only pick **one path** (either left or right), because we can't "split" the path upwards.

So:

- Update global max if current node gives better `left + root + right`
- Return `root + max(left, right)` to parent (one side only)

---

### Approach:

1. Traverse using **post-order** (left-right-root).
2. For each node:
    - Get `max path sum` from left and right children (only positive).
    - Update global max using: `left + right + node.val`
    - Return the best one-sided path: `node.val + max(left, right)`

> ❗ Always discard negative paths (Math.max(0, recursion))
>

---

### Mermaid Diagram (Call Stack)

```mermaid
        1
       / \
      2   3

postOrderTraversal(1)
├─ left = postOrderTraversal(2) = 2
├─ right = postOrderTraversal(3) = 3
└─ update ans = max(ans, 2+1+3) = 6
```

---

### Code (Java):

```java
class Solution {
    int ans;

    int postOrderTraversal(TreeNode root) {
        if (root == null) return 0;

        int left = Math.max(0, postOrderTraversal(root.left));
        int right = Math.max(0, postOrderTraversal(root.right));

        ans = Math.max(ans, left + right + root.val);

        return root.val + Math.max(left, right); // return one path
    }

    public int maxPathSum(TreeNode root) {
        ans = Integer.MIN_VALUE;
        postOrderTraversal(root);
        return ans;
    }
}
```

---

### Dry Run Example:

Input:

```
      -10
      /  \
     9   20
        /  \
       15   7

```

- Left subtree: `postOrder(9) = 9`
- Right subtree: `postOrder(20)`
    - 15 → return 15
    - 7 → return 7
    - → `ans = max(ans, 15 + 7 + 20) = 42`

At root `-10`:

- left = 9, right = 35 → update not needed

Final answer = **42**

---

### 🔹Time & Space Complexity:

| Complexity | Value |
| --- | --- |
| Time | `O(N)` |
| Space | `O(H)` – due to recursion stack (H = height of tree) |

---

---

# 🔸 Travelling Salesman Problem (TSP)

## Problem Statement

You are given `n` cities and a **cost matrix** `cost[i][j]` where `cost[i][j]` represents the cost of traveling from city `i` to city `j`.

The goal is to find the **minimum cost** of a tour that:

1. Starts from city `0`,
2. Visits every city **exactly once**,
3. Returns back to city `0`.

This is the **classical NP-hard problem**, but with **Dynamic Programming + Bitmasking**, we can solve it in **O(n·2^n)** time.

---

## Examples

### Example 1

**Input:**

```java
cost = {
 {0, 10, 15, 20},
 {10, 0, 35, 25},
 {15, 35, 0, 30},
 {20, 25, 30, 0}
}
```

**Output:**

```bash
80
```

**Explanation:**
One optimal path is:
$0 → 1 → 3 → 2 → 0$  with cost = 10 + 25 + 30 + 15 = **80**

---

## Recurrence Relation

Let `dp[mask][i]` = minimum cost to start from city `0`, visit all cities in `mask`, and end at city `i`.

$$
dp[mask][i] = \min_{j \in mask, j \neq i} \Big( dp[mask \setminus \{i\}][j] + cost[j][i] \Big)

$$

Base case:

$$

dp[1<<0][0] = 0

$$

(only city 0 visited and ending at 0 costs 0)

---

## Top-Down Recursive Form (Memoization)

```java
public int totalCost(int mask, int curr, int n, int[][] cost, int[][] memo) {
    if (mask == (1 << n) - 1) { // all cities visited
        return cost[curr][0];   // return to start
    }

    if (memo[curr][mask] != -1) return memo[curr][mask];

    int ans = Integer.MAX_VALUE;
    for (int next = 0; next < n; next++) {
        if ((mask & (1 << next)) == 0) { // if not visited
            ans = Math.min(ans,
                cost[curr][next] + totalCost(mask | (1 << next), next, n, cost, memo));
        }
    }

    return memo[curr][mask] = ans;
}

public int tsp(int[][] cost) {
    int n = cost.length;
    int[][] memo = new int[n][1 << n];
    for (int i = 0; i < n; i++) Arrays.fill(memo[i], -1);

    return totalCost(1, 0, n, cost, memo); // start from city 0
}

```

---

## Bottom-Up DP Form (Iterative)

```java
public int tspBottomUp(int[][] cost) {
    int n = cost.length;
    int[][] dp = new int[1 << n][n];

    for (int mask = 0; mask < (1 << n); mask++) {
        Arrays.fill(dp[mask], Integer.MAX_VALUE);
    }

    dp[1][0] = 0; // start at city 0

    for (int mask = 1; mask < (1 << n); mask++) {
        for (int u = 0; u < n; u++) {
            if ((mask & (1 << u)) == 0) continue;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                dp[mask | (1 << v)][v] =
                    Math.min(dp[mask | (1 << v)][v], dp[mask][u] + cost[u][v]);
            }
        }
    }

    int ans = Integer.MAX_VALUE;
    for (int i = 1; i < n; i++) {
        ans = Math.min(ans, dp[(1 << n) - 1][i] + cost[i][0]);
    }
    return ans;
}

```