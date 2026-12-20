import com.TreeNode;
// 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;
import java.util.HashSet;
import java.util.Set;
import java.math.BigInteger;
import static java.util.stream.Collectors.toMap;
// 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
public class cmp {
    // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
    public static class Solution { 
        // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minQueenMoves(int[] a, int[] b) {
        //     if (a[0] == b[0] && a[1] == b[1]) return 0;
        //     if (a[0] == b[0] || a[1] == b[1]) return 1;
        //     if (Math.abs(a[0] - b[0]) == Math.abs(a[1] - b[1])) return 1;
        //     return 2;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 636/640 passed... 亲爱的表哥的活宝妹，看不懂 failed 掉的案例，是什么意思。。。
        // public boolean canTransform(int[] a, int[] b) {
        //     int n = a.length;
        //     if (b.length != n) return false;
        //     List<int []> l = new ArrayList<>();
        //     List<int []> ll = new ArrayList<>();
        //     for (int i = 0; i < n; i++) {
        //         if (a[i] == b[i]) continue;
        //         l.add(new int [] {a[i], b[i], i});
        //         ll.add(new int [] {a[i] - b[i], i});
        //     }
        //     // 按【Ai: 升序排列】方便 O(logN) 二分查找
        //     Collections.sort(l, (x, y)->(x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]));
        //     Collections.sort(ll, (x, y)->(x[0] != y[0] ? x[0] - y[0] : x[1] - y[1])); // 按〇升序排列
        //     Arrays.sort(a);Arrays.sort(b);
        //     boolean valid = true;
        //     long r = 0l, rr = 0l;
        //     for (int i = 0; i < n; i++) {
        //         if (a[i] != b[i]) //{
        //             valid = false;
        //             // break;
        //         // }
        //         r += (long)a[i];
        //         rr += (long)b[i];
        //     }
        //     if (valid) return true;
        //     if (r == rr) return true;
        //     int m = l.size();
        //     boolean [] f = new boolean [n];
        //     for (int i = 0; i < m; i++) {
        //         if (f[l.get(i)[2]]) continue;
        //         // if (a[i] > b[i]) return false;
        //         Comparator<int[]> arrayComparator = (x, y) -> Integer.compare(x[0], y[0]);
        //         int [] key = new int [] {b[i] - a[i], 0};
        //         int j = Collections.binarySearch(ll, key, arrayComparator);
        //         // System.out.println("i: " + i + " " + "j: " + j);
        //         System.out.println("l.get(i)[2]: " + l.get(i)[2] + " " + "j: " + j);
        //        if (j < 0) return false;
        //        while (j < m && f[ll.get(j)[1]]) j++;
        //         if (j == m) return false;
        //         f[ll.get(j)[1]] = true;
        //     }
        //     return true;
        // }
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 636/640 passed... 亲爱的表哥的活宝妹，看不懂 failed 掉的案例，是什么意思。。。
        // public boolean canTransform(int[] a, int[] b) {
        //     int n = a.length;
        //     int [] f = new int [n];
        //     Arrays.fill(f, Integer.MIN_VALUE / 2);
        //     for (int i = 0; i < n-1; i++) {
        //         int v = (f[i] == Integer.MIN_VALUE / 2 ? a[i] : f[i]);
        //         if (v == b[i]) continue;
        //         f[i+1] = (int)((long)v + (long)a[i+1] - (long)b[i]);
        //         f[i] = v + a[i+1] - f[i+1];
        //     }
        //     System.out.println(Arrays.toString(f));
        //     return (f[n-1] == Integer.MIN_VALUE / 2 && a[n-1] == b[n-1] || f[n-1] == b[n-1]);
        // }
        // int []  a = new int []  {1000000000, 1000000000, 1000000000, 1000000000, 294967296};
        // int [] b = new int [] {0,0,0,0,0};
        // System.out.println(Arrays.toString(a));
        // System.out.println(Arrays.toString(b));

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] rearrangeArray(int[] a) {
        //     int n = a.length, i = 0;
        //     TreeMap<Integer, Integer> m = new TreeMap<>(), t = new TreeMap<>();
        //     for (int v : a) 
        //         m.put(v, m.getOrDefault(v, 0) + 1);
        //     int [] f = new int [n];
        //     while (m.size() > 0) {
                
        //         for (int key : m.keySet()) {
        //             f[i++] = key;
        //             int v = m.get(key);
        //             if (--v > 0)
        //                 t.put(key, v);
        //         }
        //         m.clear();
        //         m.putAll(t);
        //         t.clear();
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 思路想得不够透彻，选了第2 高频次的数，但当有多个备选，位置下标 idx-matters....
        // public int maxEqualAdjacentPairs(int[] a) {
        //     int n = a.length, r = 0, v = 0;
        //     if (Arrays.stream(a).distinct().count() == 1) return n-1;
        //     Map<Integer, Integer> m = new HashMap<>();
        //     for (int x : a) 
        //         m.put(x, m.getOrDefault(x, 0) + 1);
        //     int maxCnt = Collections.max(m.values()), key = 0, sec = 0, secCnt = 0;
        //     for (Map.Entry<Integer, Integer> en : m.entrySet()) {
        //         v = en.getValue();
        //         if (v == maxCnt) {
        //             key = en.getKey();
        //         } else if (v > secCnt) {
        //             secCnt = v;
        //             sec = en.getKey();
        //         }
        //     }
        //     for (int i = 0; i < n; i++) {
        //         if (a[i] == sec) {
        //             a[i] = key;
        //             // if (i == 0) continue;
        //             if (i > 0 && a[i] == a[i-1])  r++;
        //         } else if (a[i] == key && i > 0 && a[i] == a[i-1]) r++;
        //     }
        //     return r;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int maxSubarray(int[] a) {
        //     int n = a.length;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 如果不能转化为【图 Graph】的思路来问题，就想到先前有个什么【接龙型动规】
        // // 【接龙型动规】
        // // 亲爱的表哥的活宝妹，今天晚上电脑没电了。。。笨宝妹晚上想想这个破烂题目，明天再接着这里写这组破烂题目
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long maxEarnings(int[][] a) {
        //     int n = a.length;
        //     // 不知道：数组是否是有序排列的
        //     // Arrays.sort(a, (x, y)->(x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]));
        //     // 【结束时间：升序】
        //     Arrays.sort(a, (x, y)->(x[1] != y[1] ? x[1] - y[1] : x[0] - y[0]));
        //     // 截止【结束时间】：所能获得的最大利润
        //     TreeMap<Integer, Long> m = new TreeMap<>();
        //     for (int i = 0; i < n; i++) {
        //     }
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minRotations(String S) {
        //     int n = S.length(); char [] s = S.toCharArray();
        //     System.out.println(Arrays.toString(s));
        //     int f = 0, r = 0; // r: current
        //     for (int i = 0; i < n; i++) {
        //         int v = s[i] - '0';
        //         f += Math.min(Math.abs(v - r), Math.min(r + 10 - v, 10 - r + v));
        //         r = v;
        //         System.out.println("f: " + f + " " + "r: " + r);
        //     }
        //     return f;
        // }

        // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，不想再写这个破烂题目了，太恶心人了。。。。
        // public int minRotations(int n, String S) {
        //     char [] s = S.toCharArray();
        //     int [] f = new int [n], g = new int [n];
        //     helperRotation(S, f);
        //     // Arrays.fill(g, -(s[n-1]-'0'));
        //     g[0] = -(s[n-1]-'0');
        //     // System.out.println(Arrays.toString(g));
        // helperRotation(new StringBuilder(S).reverse().toString(), g);
        //     System.out.println(Arrays.toString(f));
        //     System.out.println(Arrays.toString(g));
        //     int ans = f[n-1], v = s[n-1] - '0', r = 0;
        //     for (int i = 0; i < n-1; i++) {
        //         System.out.println("\n i: " + i);
        //         r = (i == 0 ? 0 : s[i-1]-'0');
        //         // System.out.println("((i == 0 ? 0 : f[i-1]) + g[n-1-(i == 0 ? 0 : i-1)] + Math.min(Math.abs(v - r), Math.min(r + 10 - v, 10 - r + v))): " + ((i == 0 ? 0 : f[i-1]) + g[n-1-(i == 0 ? 0 : i-1)] + Math.min(Math.abs(v - r), Math.min(r + 10 - v, 10 - r + v))));
        //         // System.out.println("Math.abs(v-r): " + Math.abs(v-r) + " " + "Math.min(r + 10 - v, 10 - r + v): " + Math.min(r + 10 - v, 10 - r + v));
        //         // if (i > 0) {
        //         //     System.out.println("f[i-1]: " + f[i-1] + " " + "g[n-1-(i == 0 ? 0 : i-1)]: " + g[n-1-(i == 0 ? 0 : i-1)]);
        //         //     System.out.println("f[i-1] + g[n-1-(i == 0 ? 0 : i-1)]: " + f[i-1] + g[n-1-(i == 0 ? 0 : i-1)]);
        //         // }
        //         ans = Math.min(ans, (i == 0 ? 0 : f[i-1]) + g[n-1-(i == 0 ? 0 : i)]
        //                        + Math.min(Math.abs(v - r), Math.min(r + 10 - v, 10 - r + v))); 
        //         System.out.println("r: " + r + " " + "ans: " + ans);
        //     }
        //     return ans;
        // }
        // void helperRotation(String S, int [] f) {
        //     int n = S.length(); char [] s = S.toCharArray();
        //     System.out.println(Arrays.toString(s));
        //     int r = 0; // r: current
        //     for (int i = 0; i < n; i++) {
        //         int v = s[i] - '0';
        //         f[i] += (i == 0 ? 0 : f[i-1]) + Math.min(Math.abs(v - r), Math.min(r + 10 - v, 10 - r + v));
        //         r = v;
        //     }
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long maxAlternatingSum(int[] a) {
        //     int n = a.length;
        //     // 【偶奇下标、分别的、前缀和】预处理
        //     long [] f = new long [n+1], g = new long [n+1]; // Even Odd
        //     Arrays.fill(f, Long.MIN_VALUE / 2);
        //     Arrays.fill(g, Long.MIN_VALUE / 2);
        //     for (int i = 0; i < n; i++) 
        //         if (i % 2 == 0) {
        //             // f[i+1] = (i == 0 ? 0 : f[i-1]) + a[i];
        //             f[i+1] = (i == 0 ? 0 : f[i]) + a[i];
        //             if (i > 0)
        //                 g[i+1] = g[i];
        //             else if (n > 1)
        //                 g[i+1] = 0;
        //         } else {
        //             // g[i+1] = (i == 1 ? 0 : g[i-1]) + a[i];
        //             g[i+1] = (i == 1 ? 0 : g[i]) + a[i];
        //             f[i+1] = f[i];
        //         }
        //     System.out.println(Arrays.toString(f));
        //     System.out.println(Arrays.toString(g));
        //     long r = f[n] - (g[n] == Long.MIN_VALUE / 2 ? 0 : g[n]);
        //     // 遍历：被删除下标 i 元素后的、全局最优解
        //     for (int i = 0; i < n; i++) {
        //         // 删除【偶数下标】
        //         if (i % 2 == 0) {
        //             r = Math.max(r, (i == 0 ? g[n] - (f[n] - a[i])
        //                              : f[i] - g[i] + (g[n]-g[i] - (f[n]-f[i+1]))));
        //         }
        //         // 删除【奇数下标】
        //         else {
        //             r = Math.max(r, (i == n-1 ? f[n]-g[n-1]
        //                              : f[i]-g[i] + (g[n]-g[i+1]) - (f[n]-f[i])));
        //         }
        //     }
        //     return r;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] maxProductPair(int[] a, int v) {
        //     int n = a.length, max = Integer.MIN_VALUE / 2;
        //     int [] f = new int [2]; Arrays.fill(f, -1);
        //     for (int i = 0; i < n-1; i++)
        //         for (int j = i+1; j < n; j++) {
        //             if (a[i] == a[j]) continue;
        //             if (a[i] + a[j] == v && a[i] * a[j] > max) {
        //                 max = a[i] * a[j];
        //                 f[0] = (a[i] > a[j] ? i : j);
        //                 f[1] = (a[i] > a[j] ? j : i); 
        //             }
        //         }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int resilientSubarray(int[] a, int k) {
        //     int n = a.length, ans = 1;
        //     int [] f = new int [n], r  = new int [n];
        //     for (int i = 0; i < n; i++) {
        //         f[i] = a[i] % k;
        //         r[i] = (i == 0 ? 0 : r[i-1]) + a[i]; // preSum
        //     }
        //     for (int i = 0; i < n-1; i++) {
        //         int j = i+1;
        //         while (j < n && f[j] == f[i]) j++;
        //         if ((r[j-1] - r[i]) % k == 0) {
        //             ans = Math.max(ans, j-i);
        //             i = j-1; 
        //         }
        //     }
        //     return ans;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // TLE TLE TLE ...
        // public int resilientSubarray(int[] a, int k) {
        //     int n = a.length, ans = 1;
        //     int [] f = new int [n], g = new int [n];
        //     long [] r = new long [n];
        //     for (int i = 0; i < n; i++) {
        //         f[i] = a[i] % k;
        //         r[i] = (i == 0 ? 0l : r[i-1]) + (long)a[i]; // preSum
        //     }
        //     System.out.println(Arrays.toString(f));
        //     System.out.println(Arrays.toString(r));
        //     for (int i = 0; i < n; i++) {
        //         g[i] = i;
        //         int j = i+1;
        //         while (j < n && f[j] == f[i]) j++;
        //         if (j-1 != i)
        //             Arrays.fill(g, i, j-1, j-1);
        //     }
        //     System.out.println(Arrays.toString(g));
        //     // 【TODO：】改状下面的方法，把它改写成不超时 
        //     for (int i = 0; i < n-1; i++) {        // 遍历了：【所有可能性的、打头】。。
        //         if (g[i] != i && (r[g[i]] - r[i]) % k == 0) {
        //             ans = Math.max(ans, g[i]-i + 1);
        //             i = g[i]; 
        //         }
        //     }
        //     return ans;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public boolean threeFibonacciSum(int n) {
        //     if (n % 2 == 1) return false;
        //     int m = 46;
        //     int [] f = new int [m];
        //     f[1] = f[2] = 1;
        //     for (int i = 3; i < m; i++)
        //         f[i] = f[i-1] + f[i-2];
        //     for (int i = 0; i < m-1; i++)
        //         if (f[i] + f[i+1] == n / 2) return true;
        //     return false;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // class BusBooking {
        // int [][] f, g;
        // int n, t, tt;
        // public BusBooking(int n) {
        //     this.n = n; 
        //     f = new int [4][n];
        //     g = new int [4][n];
        // }
        // public void toggle(String seat) {
        //     int i = seat.charAt(0)-'A', j = Integer.parseInt(seat.substring(1))-1;
        //     f[i][j] = 1 - f[i][j];
        //     if (f[i][j] == 1) {
        //         if (i == 1 || i == 2) t += 1;
        //         else {
        //             if (i == 0 && f[1][j] == 1 || i == 3 && f[2][j] == 1) {
        //                 t += 3;
        //                 g[i][j] = 1;
        //             }
        //             else t += 1;
        //         }
        //         tt += 1;
        //     } else {
        //         if (g[i][j] == 1) {
        //             t -= 3;
        //             g[i][j] = 0;
        //         } else t -= 1;
        //         tt -= 1;
        //     }
        // }
        // public int getTotalTime() {
        //     return t;
        // }
        // public int getMinTime() {
        //     return tt;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】 
        // // TLE TLE TLE 984 / 1000 testcases passed
        // public List<Integer> maxPrimes(int n, int s) {
        //     if (s == 1) return new ArrayList<>();
        //     // [1000,000] 以内的质数链条
        //     List<Integer> l = new ArrayList<>();
        //     for (int i = 2; i <= n; i++) 
        //         if (isPrime(i))
        //             l.add(i);
        //     int m = l.size();
        //     if (m == 0) return new ArrayList<>();
        //     // 【递增、有序数组、前缀和】
        //     long [] f = new long [m];
        //     f[0] = (long)l.get(0);
        //     for (int i = 1; i < m; i++)
        //         f[i] = f[i-1] + (long)l.get(i);
        //     // 【二分查找 O(NlogN)】
        //     int idx = Arrays.binarySearch(f, s);
        //     if (idx >= 0) 
        //         return l.subList(0, idx+1);
        //     int j = -1 * idx - 1;
        //     if (j == m) return l;
        //     if (f[j] - 2l <= (long)s)
        //         return l.subList(1, j+1);
        //     return l.subList(0, j);
        // }
        // boolean isPrime(int v) {
        //     if (v == 1) return false;
        //     if (v < 4) return true;
        //     for (int i = 2; i * i <= v; i++) 
        //         if (v % i == 0) return false;
        //     return true;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minDeletions(int[] a) {
        //     int n = a.length, i = 0, j = 0, f = 0;
        //     while (i < n-1) {
        //         j = i+1;
        //         while (j < n && a[j] == a[i]) {
        //             f++;
        //             j++;
        //         }
        //         if (j == n) return f;
        //         i = j;
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] lastVisitedCell(char[][] a) {
        //     int m = a.length, n = a[0].length;
        //     boolean [][] f = new boolean [m][n];
        //     int i = 0, j = 0, l = 0, r = 0;
        //     while (i >= 0 && i < m && j >= 0 && j < n && !f[i][j]) {
        //         f[i][j] = true; l = i; r = j;
        //         if (a[i][j] == 'L')
        //             --j;
        //         else if (a[i][j] == 'R')
        //             ++j;
        //         else if (a[i][j] == 'U')
        //             --i;
        //         else if (a[i][j] == 'D')
        //             ++i;
        //     }
        //     return new int [] {l, r};           
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int findColoredRoot(int[][] egs, String S) {
        //     n = egs.length+1; s = S.toCharArray();
        //     g = new ArrayList [n];
        //     Arrays.setAll(g, z -> new ArrayList<Integer>());
        //     for (int [] e : egs) {
        //         int u = e[0], v = e[1];
        //         g[u].add(v);
        //         g[v].add(u);
        //     }
        //     // possible Root 链条 
        //     List<Integer> li = new ArrayList<>();
        //     for (int i = 0; i < n; i++) {
        //         List<Integer> l = g[i];
        //         if (sameColor(l) && l.size() <= 2)
        //             li.add(i);
        //     }
        //     if (li.size() == 0) return -1;
        //     for (int i : li) {
        //         if (isValidRoot(i, s[i], -1))
        //             return i;
        //     }
        //     return -1;
        // }
        // List<Integer> [] g; 
        // int n; char [] s;
        // boolean isValidRoot(int u, char c, int p) {
        //     if (s[u] != c) return false;
        //     char cc = (c == 'R' ? 'B' : (c == 'B' ? 'W' : 'R'));
        //     for (int v : g[u]) {
        //         if (v == p) continue;
        //         if (!isValidRoot(v, cc, u)) return false;
        //     }
        //     return true;
        // }
        // boolean sameColor(List<Integer> l) {
        //     char c = s[l.get(0)];
        //     for (int v : l) 
        //         if (s[v] != c)
        //             return false;
        //     return true;
        // }

        // public void removeRange(int left, int right) {
        //     Range high = new Range(right, right);
        //     while (true) {
        //         Range r = ts.lower(high);
        //         if (r == null || r.right <= left) break;
        //         if (r.right > right)
        //             ts.add(new Range(right, r.right));
        //         if (r.left < left)
        //             ts.add(new Range(r.left, left));
        //         ts.remove(r);
        //     }
        // }
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，记得：有个 mergeInterval 相关的题目题型
        // class Range implements Comparable<Range> { // 【重要：】只有这样，才可以借助 TreeSet 等数据结构简单查询，就不用自己再写二分搜索了。。。
        //     public int l, r;
        //     public Range(int l, int r) {
        //         this.l = l;
        //         this.r = r;
        //     }
        //     @Override public int compareTo(Range other) { // 这里，我按结束时间升序排列
        //         return this.l != other.l ? this.l - other.l : this.r - other.r;
        //     }
        // }
        // public void addRange(int left, int right, TreeSet<Range> ts) {
        //     int nl = left, nr = right;
        //     Range high = new Range(right, Integer.MAX_VALUE);
        //     while (true) { // 遍历：【自大到小】遍历，会自动合并所有 overlap 的 Range
        //         Range r = ts.lower(high);
        //         if (r == null || r.right < left) break;
        //         if (r.right > right) nr = r.right;
        //         if (r.left < left) nl = r.left;
        //         ts.remove(r);
        //     }
        //     ts.add(new Range(nl, nr));
        // }
        // public boolean queryRange(int left, int right, TreeSet<Range> ts) {
        //     Range target = ts.floor(new Range(left, Integer.MAX_VALUE));
        //     return target != null && target.left <= left && target.right >= right;
        // }
        // // 【TODO：】需要一个改写版本的，可以查询【多个片段，能够合并成目标片段】的 Override 方法 for f
        // public boolean queryRange(int left, int right, TreeSet<Range> ts) {
        //     Range target = ts.floor(new Range(left, Integer.MAX_VALUE));
        //     return target != null && target.left <= left && target.right >= right;
        // }
        // public int minSelection(int[][] a, int[][] b) {
        //     int m = a.length, n = b.length;
        //     Arrays.sort(a, (x, y) -> (x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]));
        //     // target: 合并了的【有序、不 overlap 片段集】
        //     TreeSet<Range> f = new TreeSet<>((a, b)->(a.l != b.l ? a.l - b.l : a.r - b.r)); // 【TODO：】右端点升序，重新排序。。。
        //     TreeSet<Range> ff = new TreeSet<>((a, b)->(a.l != b.l ? a.l - b.l : a.r - b.r));
        //     for (int [] v : b) 
        //         addRange(v[0], v[1], ff);
        //     // 选择：保留【可能完全覆盖的、最大片段】
        //     List<Range> li = new ArrayList<>(), ll = new ArrayList<>();
        //     int i = 0, j = 0;
        //     while (i < m) {
        //         j = i+1;
        //         while (j < m && a[j][0] == a[i][0]) j++;
        //         li.add(a[j-1][0], a[j-1][1]);
        //         i = j;
        //     }
        //     for (Range r : li) f.add(r); // <<<<<<<<<<<<<<<<<<<< 不能合并：源片段
        //     TreeMap<Integer, Integer> dp = new TreeMap<>();
        //     Iterator<Range> it = f.iterator();
        //     while (it.hasNext()) 
        //         ll.add(it.next); // <<<<<<<<<<<<<<<<<<<< 
        //     // 遍历【完全不 overlap 的、目标片段】
        //     for (int i = 0; i < ll.size(); i++) {
        //         Range r = ll.get(i);
        //         if (queryRange(r.l, r.r. f)) { // 存在【1 个片段】可以完全覆盖
        //             if (i == 0)
        //                 dp.put(i, 1);
        //             else dp.put(i, dp.get(i-1) + 1);
        //         } else { // 【TODO：】可能【多个片段，终于，可以完全覆盖】
        //             // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        //             // 亲爱的表哥的活宝妹，改天再写这个破烂题目
        //         }
        //     }
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int peakValleyDifference(int[] a) {
        //     int n = a.length, f = 0;
        //     for (int i = 1; i < n-1; i++) {
        //         if (a[i-1] < a[i] && a[i] > a[i+1])
        //             f += a[i];
        //         else if (a[i-1] > a[i] && a[i] < a[i+1])
        //             f -= a[i];
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int countMagicalPairs(String S) {
        //     int n = S.length(), r = 0; char [] s = S.toCharArray();
        //     int [][] f = new int [n][n];
        //     Set<Character> sc = new HashSet<>();
        //     for (int i = 0; i < n; i++) {
        //         sc.clear();
        //         for (int j = i; j < n; j++) {
        //             sc.add(s[j]);
        //             f[i][j] = sc.size();
        //         }
        //     }
        //     for (int i = 0; i < n-1; i++) 
        //         for (int j = i; j < n-1; j++) 
        //             for (int k = j+1; k < n; k++) 
        //                 if (f[i][j] == f[j+1][k]) r++;
        //     return r;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // TLE TLE TLE 955/1000 passed ... O(NN) 亲爱的表哥的活宝妹，晚点儿再写这个破烂题目
        // // 这个破烂题目，不应该是：遍历【左端点：以左端点为（最大值、或是最小值）来遍历到向右可以延展到的最右端，然后数个数吗，亲爱的表哥的活宝妹、笨宝妹？？？！！！
        // public long countSubarrays(int[] a, int minK, int maxK) {
        //     int n = a.length, i = 0, j = 0, p = 0;
        //     long f = 0l;
        //     while (i < n) {
        //         if (a[i] < minK || a[i] > maxK) {
        //             i++;
        //             continue;
        //         } else if (i > 0 && a[i] == a[i-1]) {
        //             f += (long)--p ;
        //             i++;
        //             continue;
        //         }
        //         j = i + 1;
        //         while (j < n && minK <= a[j] && a[j] <= maxK) j++;
        //         p = j - i;
        //         f += (long)(j - i);
        //         i++;
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，把前一题目，【小规模的 N=2000 的 O(N × N × N)】转化为现在（大规模 N=10^5 的。O(N × 26 × 26)）就可以了
        // // 改进是：外循环每个下标 i, 内循环 j 及内循环 k 不再遍历所有 N, 而仅只遍历最大可能的 26 就可以，不会超时 TLE
        // // 亲爱的表哥的活宝妹，感觉：思路无限清楚，可是下午思路写到这里，细节上脑袋有点儿发昏了。。。改天再接着写这个破烂题目。。。。亲爱的表哥的活宝妹，今天写这些写 sick 了，改天再写。。。
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long countMagicalPairs(String S) {
        //     int n = S.length(), j = 0, r = 0, l = 0, ll = 0; char [] s = S.toCharArray();
        //     long ans = 0l;
        //     Set<Character> sc = new HashSet<>(), sr = new HashSet<>();
        //     long cur = 0l;
        //     for (int i = 0; i < n-1; i++) { // j: distance
        //         System.out.println("\n i: " + i);
        //         sc.clear();
        //         cur = 0l;
        //         r = i;
        //         // toContinue = false;
        //         while (r < n-1) { // 循环 j:
        //             sc.add(s[r]);
        //             j = sc.size();
        //             System.out.println("i: " + i + " " + "j: " + j);
        //             // 后续字符串：【不够长】
        //             if (j > n - r - 1) break;
        //             sr.clear();
        //             l = r+1;
        //             while (l < n && sr.size() < j) { // 【TODO：】这里要区分 <j 和 ==j 才能数有效个数
        //                 sr.add(s[l]);
        //                 l++;
        //             } // l == n || sr.size() == j
        //             System.out.println("r: " + r + " " + "j: " + j + " " + "l: " + l);
        //             if (sr.size() < j || l >= n-1) {
        //                 if (l >= n-1) {
        //                     // 亲爱的表哥的活宝妹的脑袋，现在正在这个细节上发昏。。。亲爱的表哥的活宝妹，亲爱的表哥的活宝妹、笨宝妹。。。
        //                     int counts = l - r - (l == n && sr.size() == j ? 1 : 0);
        //                     // int counts = l - r - (l == n ? 1 : 0);
        //                     // int counts = l - r - 1;
        //                     ans += (long)counts;
        //                 }
        //                 System.out.println("r: " + r + " " + "j: " + j + " " + "ans 0: " + ans);
        //                 r++;
        //                 continue;
        //             }
        //             // if (l == n) f[i][j] = 1;
        //             ll = l + 1; // 循环 k
        //             sr.add(s[ll]);
        //             while (ll < n && sr.size() == j) {
        //                 ll++;
        //                 sr.add(s[ll]);
        //             }
        //             // if (sr.size() == j) // ll = n;
        //             ans += (long)(ll - l);
        //             System.out.println("r: " + r + " " + "j: " + j + " " + "ans 1: " + ans);
        //             r++;
        //         }
        //         System.out.println("i: " + i + " " + "ans: " + ans);
        //     }
        //     return ans;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int calculateScore(int a, int b) {
        //     int x = Integer.bitCount(a), y = Integer.bitCount(b);
        //     if (x >= y) return x * y;
        //     return y / x;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long maximizeSum(int[] a, int k) {
        //     int n = a.length;
        //     Queue<long []> q = new PriorityQueue<long []>((x, y) -> (-1 * Long.compare(x[2], y[2])));
        //     for (int v : a) q.offer(new long [] {(long)v, getMax(v), getMax(v) - (long)v});
        //     long f = 0;
        //     while (k > 0 && !q.isEmpty()) {
        //         long [] v = q.poll();
        //         if (v[2] != 0l) {
        //             f += v[1];
        //             --k;
        //         } else f += v[0];
        //     }
        //     while (!q.isEmpty())
        //         f += q.poll()[0];
        //     return f;
        // }
        // int getMax(int v) {
        //     char [] digits = String.valueOf(v).toCharArray();
        //     // 1. Sort in ascending order ('0' to '9')
        //           Arrays.sort(digits);
        //     // 2. Reverse the array in-place to get descending order ('9' to '0')
        //     int left = 0;
        //     int right = digits.length - 1;
        //     while (left < right) {
        //         char temp = digits[left];
        //         digits[left] = digits[right];
        //         digits[right] = temp;
        //         left++;
        //         right--;
        //     }
        //     return Integer.parseInt(new String(digits));
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int countStaircase(int[] a) {
        //     int n = a.length;
        //     Map<Integer, List<Integer>> m = new HashMap<>();
        //     for (int i = 0; i < n; i++)
        //         m.computeIfAbsent(a[i], z -> new ArrayList<>()).add(i);
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minMergedInteger(int[] a) {
        //     int n = a.length, f = 90000027;
        //     for (int i = 0; i < n-1; i += 2)
        //         f = Math.min(f, Integer.parseInt(new StringBuilder(String.valueOf(a[i]) + String.valueOf(a[i+1])).toString()));
        //     return f;
        // }

        // 【亲爱的表哥的活宝妹，不喜欢今天晚上的这组破烂题目，亲爱的表哥的活宝妹，改天，下个周再继续写】，这个周亲爱的表哥的活宝妹，亲爱的表哥的活宝妹、笨宝妹不想再写这组恶心吧啦的破烂题目了。。。
        // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long minimumMaxValue(int n, int idx, int v) {
        //     long [] f = new long [n];
        //     f[idx] = (long)v;
        //     if (idx == 0)
        //         return (long)(v % 2 == 0 ? 2l * (v / 2 + (n - (idx+1))) : (idx == n-2 ? 2l * v : 2l * (v + n - (idx + 2))));
        //     for (int i = idx-1; i < n; i++) {
        //         // 【TODO：】这里像是要遍历 module=234567...
        //         f[i] = (long)(v % 2 == 0 ? 2 * (f[i+1]/2 - 1) : )
        //     }
        // }
        
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minOperations(int[] a, int[] b, int k) {
        //     int n = a.length, r = 0;
        //     // Integer [] f = IntStream.rangeClosed(0, n-1).boxed().map(z->a[n-1-z]).toArray();
        //     Integer [] f = new Integer [n];
        //     for (int i = 0; i < n; i++)
        //         // f[i]//  = i;
        //         // Arrays.sort(f, (x, y)-> a[x] - a[y]);
        //         // System.out.println(Arrays.toString(f));
        //         // // 遍历：【123...n】
        //         // for (int i = 0; i < n; i++) {
        //         //     if (a[f[i]] == i+1
        //         // }
        //         return 0;
        // }
        
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minActivationCost(int[][] egs, int[] a) {
        //     n = egs.length; this.a = a; 
        //     g = new ArrayList [n];
        //     Arrays.setAll(g, z -> new ArrayList<int []>());
        //     for (int [] e : egs) {
        //         int u = e[0], v = e[1], c = e[2];
        //         g[u].add(new int [] {v, c});
        //         g[v].add(new int [] {u, c});
        //     }
        // }
        // List<int []> [] g; int [] a;
        // int n;

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public List<List<String>> findMismatchedSegments(String S, String T) {
        //     int n = S.length(), i = 0, j = 0;
        //     char [] s = S.toCharArray(), t = T.toCharArray();
        //     List<List<String>> ll = new ArrayList<>();
        //     while (i < n) {
        //         if (s[i] == t[i]) {
        //             i++;
        //             continue;
        //         }
        //         j = i+1;
        //         while (j < n && s[j] != t[j]) j++;
        //         ll.add(List.of(S.substring(i, j), T.substring(i, j)));
        //         i = j;
        //     }
        //     return ll;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int countSuffix(int[] a, int[] b) {
        //     int n = a.length, j = n-2, i = 0, max = Arrays.stream(a).max().getAsInt(), r = 1; // ++j
        //     if (Arrays.stream(a).max().getAsInt() != Arrays.stream(b).max().getAsInt()) return 0;
        //     if (n ==1) return (a[0] == b[0] ? 1 : 0);
        //     if (n == 2 && b[n-1] > b[n-2]) return (a[0] == b[0] && a[1] == b[1] ? 1 : 0);
        //     while (j >= 0 && b[j] >= b[j+1]) --j;
        //     while (i <= j && a[i] == b[i]) i++;
        //     System.out.println("i: " + i + " " + "j: " + j);
        //     if (i <= j) return 0;
        //     int [] f = new int [max+1];
        //     for (int v : a) f[v]++;
        //     for (int v : b) 
        //         f[v]--;
        //     if (!(Arrays.stream(f).distinct().count() == 1 && f[max] == 0)) return 0;
        //     ++j;
        //     while (j < n) {
        //         if (a[j] == b[j]) {
        //             ++r;
        //             ++j;
        //         } else // a[j] != b[j]
        //             return r;
        //     }
        //     return r - (a[n-1] == b[n-1] ? 1 : 0);
        // }

//         // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
//         // 亲爱的表哥的活宝妹，亲爱的表哥的活宝妹、笨宝妹，今天晚上掐这个破烂题目，用了九牛二虎之力。。。
//         // 590 / 1007 testcases passed
//         // 亲爱的表哥的活宝妹的脑袋，今天晚上已经傻掉了、、、亲爱的表哥的活宝妹，改天再写
//         // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
//         public long minCost(int n, String S, int[][] egs) {
//             g = new ArrayList [n]; this.n = n; s = S.toCharArray();
//             Arrays.setAll(g, z -> new ArrayList<>());
//             for (int [] e : egs) {
//                 int u = e[0], v = e[1];
//                 g[u].add(v);
//                 g[v].add(u);
//             }
//             // 变【无向图】为（有向图）
//             dfs(0, -1);
//             // buildNodeTree 【有向树】: （预处理、动规所要用到的数据），如最长相连红路径 path 的节点个数等
//             Node r = buildNodeTree(0);
//             // 【TODO：】写个自定义类，每个节点纪录【此根节点：子树的大小，子树红节点的总个数】。
//             // 上面这步不难；但是笨宝妹，还没能想清楚：之后的【动规】：怎么才能遍历所有的可能性？？？
// // <<<<<<<<<<<<<<<<<<<< 或许，笨宝妹可以把这个破烂题目手指掐出来？？？
//             // // 【树型动规】：每个节点【0/1 红蓝】2 种可能性；
//             // // 目的：（红节点相连）
//             // 2 种实现方法：
//             //     1. 【增加：红节点个数】使红节点最终可连通
//             //     2. 【减少：红节点个数】使（所剩余的红节点）相连即可；不限于仅剩余1 个红节点，可以剩余更多红节点，只要它们是相连的
//             // 【动规、记忆数组】：
//             // long [][] f = new long [n][2]; // 【0: 蓝； 1: 红】
//             // long [] f = new long [n]; // 把蓝变红，连通的最小代价
//             // 【TODO：】核心考量点：
//             // f[i][0] 把红变蓝，但不是要变所有的，而只是变尽可能少的、使剩余（最长相连红节点）保持不动，以减少代价
//             //     f[i][0] 把红变蓝，比较好写，求【根树红节点的、总代价】 - 【某根节点红节点路径左右臂、最大代价】，就是把小代价零散红节点变蓝的总代价
//             // f[i][1] 把蓝变红，最小代价。dfs 时【自顶向下】根据父子节点红节点相关信息，决定某蓝节点是否变红，累加蓝变红的所有代价
//             // 上面两者取最小，就可以了。像是可以掐得出来的样子。。。
//             dfsBlue2Red(r, null);
//             // return Math.min(f[0][0], f[0][1]);
//             long minCost = ttRedCost - r.ll;
//             System.out.println("ttRedCost: " + ttRedCost + " " + "minCost: " + minCost + " " + "ttBlue2Red: " + ttBlue2Red);
//             System.out.println("r.ll: " + r.ll);
        //        return minCost <= ttBlue2Red ? minCost : ttBlue2Red;
        //     }
        //     List<Integer> [] g;
        //     // Set<Integer> [] g;
        //     int n; char [] s;
        //     long ttRedCost, ttBlue2Red; // totalRedCost
        //     void dfsBlue2Red(Node r, Node p) {
        //         // // 【根节点0: (蓝节点，子节点全蓝) 或是（红节点：子节点红节点 cr>=1）】当前节点不用管
        //         // if (p == null && (s[r.i] == 'B' && r.cr == 0 || s[r.i] == 'R' && r.cr > 0)
        //         //     // 【非根节点：】
        //         //     || s[r.i] == 'B'  
        //         //     || s[p.i] == 'R' && )
        //         // 当前蓝节点，且需要连通
        //         if (s[r.i] == 'B' && (p == null && r.cr > 1
        //                               || p != null && (s[p.i] == 'R' && r.cr > 0
        //                                                || r.cr > 1))) {
        //             s[r.i] = 'R';
        //             ttBlue2Red += r.s;
        //         }
        //         for (int i = 0; i < r.n.length; i++)
        //             dfsBlue2Red(r.n[i], r);
        //         // else if (s[r.i] == 'R') {
        //         // }
        // // }
        // public class Node {
        //     // l: 包括本红节点的 longest continuous red path counts lsmallSec lbigFirstBigest ll: 不包括本节点的子树最长红路径长度
        //     // 亲爱的表哥的活宝妹，还记得【有向树的、2 条最长次长路径、组合成的（树的最大走私跨度）吗】？？？
        //     // 亲爱的表哥的活宝妹，亲爱的表哥的活宝妹、笨宝妹，这里的考量标准变了
        //     // 不是【根节点、左右臂、最长次长】，而是【根节点。左右臂、最小代价、次小代价】。。。
        //     // 亲爱的表哥的活宝妹，亲爱的表哥的活宝妹、笨宝妹，这里想反了
        //     // 应该记：【根节点。左右臂、最大代价、次大代价】。。。
        //     int i, s, r, c, cr; // idx size #red childCounts redChildCounts
        //     long ls, lb, ll; 
        //     Node [] n;
        //     public Node(int idx, int c) {
        //         this.i = idx; this.c = c; 
        //         s = 1;
        //         r = 0;
        //         n = new Node [c];
        //     }
        // }
        // Node buildNodeTree(int u) {
        //     Node r = new Node(u, g[u].size());
        //     // 【叶子节点】：先特殊处理
        //     if (g[u].size() == 0) {
        //         if (s[u] == 'R') {
        //             r.r = r.cr = 1; // red
        //             r.lb = 1;
        //             r.ll = 1;
        //             ttRedCost += 1;
        //         }
        //         System.out.println("r.i: " + r.i + " " + "r.lb: " + r.lb + " " + "r.ll: " + r.ll);
        //         return r;
        //     } //else {
        //     long longestRedPathCntsLL = 0l;
        //     int redChildCounts = 0;
        //     for (int i = 0; i < g[u].size(); i++) {
        //         int v = g[u].get(i);
        //     // for (int v : g[u]) {
        //         r.n[i] = buildNodeTree(v);
        //         r.s += r.n[i].s; // 合并【儿子：子树的、大小 size】
        //         r.r += r.n[i].r; // 合并【儿子：子树的、红节点的、总个数】
        //         // ll: 不包括本节点的子树最长红路径长度  // <<<<<<<<<<<<<<<<<<<< 【TODO：】这个更新对吗？什么时候合并、本节点相关的路径？？？
        //         longestRedPathCntsLL = Math.max(longestRedPathCntsLL, r.n[i].ll); // 不管 v 是不是红节点，因为不包括 v 节点的代价
        //         // 合并【儿子：子树的、最长相连红节点的 path 里、节点总个数】 ls lb
        //         if (s[u] == 'R' && s[v] == 'R') { // 父子都为红节点，当前路径最长红节点。。。
        //             // if (r.n[i].lb > r.lb) { // 比最大的大
        //             //     r.ls = r.lb;
        //             //     r.lb = r.n[i].lb;
        //             // } else if (r.n[i].lb == r.lb || r.n[i].lb > r.ls) { // 两条同样长、最大红路径
        //             //     r.ls = r.n[i].lb;
        //             // } // 其它：比第 2 当前最长红路径短，一定不会是全局最优解，不纪录不备案
        //             if (r.n[i].ll > r.lb) { // 比最大的大
        //                 r.ls = r.lb;
        //                 r.lb = r.n[i].ll;
        //             } else if (r.n[i].ll == r.lb || r.n[i].ll > r.ls) { // 两条同样长、最大红路径
        //                 r.ls = r.n[i].ll;
        //             } // 其它：比第 2 当前最长红路径短，一定不会是全局最优解，不纪录不备案
        //         } else if (s[v] == 'R' || r.n[i].cr > 0) {
        //             redChildCounts++;
        //             if (r.n[i].cr > 0) {
        //                 r.cr ++;
        //                 if (r.n[i].ll > r.ll) {
        //                     // r.ls = r.lb;
        //                     // r.lb = r.n[i].lb;
        //                     r.ll = r.n[i].ll;
        //                 }
        //                 // else if (r.n[i].ll == r.lb || r.n[i].ll > r.ls)
        //                 //     r.ls = r.n[i].ll;
        //             }
        //         }
        //     }
        //     // }
        //     r.cr = redChildCounts;
        //     if (s[u] == 'R') {
        //         r.r ++;
        //         r.cr++;
        //         // 红节点：全局总代价
        //         ttRedCost += (long)r.s;
        //         // 最重、次重臂：累加当前根要点代价
        //         if (r.ls > 0 && r.lb > 0) {
        //             r.ls += r.s;
        //             r.lb += r.s;
        //             // r.ls += 1;
        //             // r.lb += 1;
        //             // ll: 更新当前（根节点左右臂、子树全局最重代价）
        //             if (r.ls + r.lb - r.s > longestRedPathCntsLL)
        //                 longestRedPathCntsLL = r.ls + r.lb - r.s;
        //         // } else if (r.lb > 0) {
        //         } else {
        //             r.lb += r.s;
        //             r.ll = Math.max(r.ll, r.lb); // <<<<<<<<<<<<<<<<<<<< 感觉笨宝妹现在脑袋已经傻掉了不动了。。。
        //             if (r.lb > longestRedPathCntsLL)
        //                 longestRedPathCntsLL = r.lb;
        //         }
        //         System.out.println("r(R).i: " + r.i + " " + "r.lb: " + r.lb + " " + "r.ls: " + r.ls + " r.ll: " + r.ll);
        //     } else {
        //         // System.out.println("r.i: " + r.i + " " + "r.lb: " + r.lb + " " + "r.ls: " + r.ls);
        //         System.out.println("r(B).i: " + r.i + " " + "r.cr: " + r.cr + " " + "r.ll: " + r.ll );
        //         System.out.println();
        //     }
        //     r.ll = Math.max(r.ll, longestRedPathCntsLL);
        //     System.out.println("r(Out).i: " + r.i + " " + "r.lb: " + r.lb + " " + "r.ls: " + r.ls + " r.ll: " + r.ll);
        //     return r;
        // }
        // void dfs(int u, int p) {
        //     if (p != -1)
        //         g[u].remove((Integer)p);
        //     for (int v : g[u])
        //         dfs(v, u);
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，这里不知道怎么统计个数了。。。 xyzabcuvw(xyzab)(abc=5)(bc-uvw)
        // public long countValidSubstrings(String S) {
        //     int n = S.length(); char [] s = S.toCharArray();
        //     int i = 0, j = 0;
        //     long f = 0;
        //     int idx = S.indexOf("abc");
        //     boolean once = false, p = false;
        //     while (i < n && idx >= 0) {
        //         if (!once)
        //             once = true;
        //         else if (!p)
        //             p = true;
        //         if (idx > 0)
        //             f += (long)(idx-i) * (idx-i+1)/2 + (p ? 4l : 2l) * (idx-i) + (p ? 4 : 0);
        //         f += 5l;
        //         // p = idx+1; // <<<<<<<<<<<<<<<<<<<< prev
        //         i = idx+3;
        //         idx = S.substring(idx+3).indexOf("abc");
        //         if (idx < 0) break;
        //         idx += i;
        //         System.out.println("i: " + i + " " + "idx: " + idx + " " + "f: " + f);
        //     }
        //     System.out.println("i: " + i + " " + "f: " + f);
        //     if (i < n)
        //         f += (long)(n-i) * (n-i+1)/2 + (once ? 2l * (n-i) : 0);
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public boolean canRemoveAll(int[] a, int[] b, int[] g) {
        //     int m = g.length, n = a.length, max = Arrays.stream(a).max().getAsInt();
        //     if (m < max) return false;
        //     Deque<int> [] s = new ArrayDeque[max+1];
        //     Arrays.setAll(s, z -> new ArrayDeque<>());
        //     for (int i = 0; i < n; i++) {
        //         int v = a[i];
        //         s[v].offerLast(b[i]); // 放尾巴里
        //     }
        //     for (int i = 1; i <= max; i++) {
        //         if (s[i].size() % g[i] != 0) return false;
        //         List<Integer> l = s[i];
        //         int k = 0, o = l.size(), j = o-1, v = g[i]-1;
        //         boolean valid = true;
        //         while (j >= 0) {
        //             if (j == 0 && g[i] == 1) break;
        //             else if (j == 0) return false;
        //             k = j-1;
        //             while (k >= 0 && l.get(k) == l.get(j) && v > 0) {
        //                 --k;
        //                 --v;
        //             }
        //             if (k < 0) return false;
        //             // v == 0 // 【TODO：】不是得把【中间一段链条：去掉】吗？？？
        //             l = 
        //             j = k;
        //         }
        //     }
        //     return true;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，晚餐胀傻了，脑袋不转，直接【暴力】
        // public int countConsistent(int[] a) {
        //     int n = a.length, f = 0, r = 0, min = 0;
        //     // 【遍历：子数组的、左端点】
        //     for (int i = 0; i < n; i++) {
        //         f++;
        //         r = min = a[i];
        //         for (int j = i+1; j < n; j++) {
        //             min = Math.min(min, a[j]);
        //             r &= a[j];
        //             if (r == min) f++;
        //         }
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public class Node {
        //     int i, v, s;
        //     Node [] n;
        //     public Node(int i, int v) {
        //         this.v = v; this.i = i;
        //         s = v;
        //         n = null;
        //     }
        // }
        // public int maxScore(int[] p, int[] a, int[] b) {
        //     n = p.length; this.a = a; this.b = b; 
        //     g = new ArrayList [n];
        //     Arrays.setAll(g, z -> new ArrayList<>());
        //     for (int i = 1; i < n; i++) 
        //         g[p[i]].add(i);
        //     Node r = buildNodeTree(0);
        //     return r.s;
        // }
        // List<Integer> [] g; int [] a; int [] b;
        // int n;
        // Node buildNodeTree(int i) {
        //     Node r = new Node(i, b[i]);
        //     if (g[i].size() == 0) 
        //         return r;
        //     r.n = new Node [g[i].size()];
        //     for (int j = 0; j < g[i].size(); j++) {
        //         r.n[j] = buildNodeTree(g[i].get(j));
        //         r.s += r.n[j].s;
        //     }
        //     // 【子数：Score 和，升序排序】
        //     Arrays.sort(r.n, (x, y)->(x.s != y.s ? x.s - y.s : x.i - y.i));
        //     if (a[i] == 1 || a[i] == 0 && r.n[0].s < 0)
        //         r.s -= r.n[0].s;
        //     return r;
        // }        

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 感觉、这个，最基础、最基本的 min-max 的思路，会被亲爱的表哥的活宝妹，忘记干净了。。。
        // // 那，亲爱的表哥的活宝妹，就只能先写个【记忆化深搜】了？？？亲爱的表哥的活宝妹，不知道哪里写错了，改天再接这里写。。。
        // public long maxDifference(int[] a) {
        //     n = a.length; this.a = a; 
        //     f = new Long [n][2];
        //     dfs(0, 0);
        //     System.out.println("f.length: " + f.length);
        //     for (int z = 0; z < f.length; ++z)
        //         System.out.println(Arrays.toString(f[z]));
        //     return f[0][0];
        // }
        // Long [][] f; int [] a;
        // int n;
        // long dfs(int i, int j) {
        //     if (i >= n) return 0;
        //     if (f[i][j] != null) return f[i][j];
        //     long r = Long.MIN_VALUE / 2, rr = Long.MIN_VALUE / 2;
        //     // 【只取：最左 1 个下标】
        //     if (a[i] % 3 == 0)
        //         r = Math.max(r, (long)a[i] - dfs(i+1, 1-j));
        //     else r = Math.max(r, (long)a[i] + dfs(i+1, j));
        //     // 【取：最左 2 个下标】
        //     if (i < n-1) {
        //         if ((a[i] + a[i+1]) % 3 == 0)
        //             rr = Math.max(rr, (long)(a[i] + a[i+1]) - dfs(i+2, 1-j));
        //         else rr = Math.max(rr, (long)(a[i] + a[i+1]) + dfs(i+2, j));
        //     }
        //     if (j == 0) 
        //         f[i][j] = Math.max(r, rr);
        //     else f[i][j] = Math.max(-1l * r, -1l * rr);
        //     return f[i][j];
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int countDominantElements(int[] a) {
        //     int n = a.length, f = 0;
        //     if (n == 1) return 1;
        //     for (int i = 0; i < n; i++) {
        //         if (i == 0 && a[i] >= a[i+1]) f++;
        //         else if (i == n-1 && a[i] >= a[i-1]) f++;
        //         else if (i > 0 && i < n-1 && 2 * a[i] >= a[i-1] + a[i+1]) f++;
        //     }
        //     return f;
        // }

    //     // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！
    //     // 亲爱的表哥的活宝妹，没太仔细去想这个破烂题目，不知道，是否，思路哪里想得不对。。晚点儿再回来写这个破烂题目
    //     public long minCost(int[] a) {
    //         int n = a.length, min = Integer.MAX_VALUE;
    //         long f = Long.MAX_VALUE;
    //         for (int i = 1; i < n-1; i++)
    //             min = Math.min(min, a[i]);
    //         f = min * (long)(n-1);
    //         System.out.println("f: " + f);

    // int i = 1;
    //         while (i < n && a[i] == a[i-1]) i++;
    //         if (i > 1 && i < n)
    //             f = Math.min(f, (n-1-(i-1)) * (long)a[i-1]);
    //         System.out.println("f: " + f);
    //         i = n-2;
    //         while (i >= 0 && a[i] == a[i+1]) --i;
    //         if (i < n-2 && i >= 0)
    //             f = Math.min(f, (i+1) * a[i+1]);
    //         System.out.println("f: " + f);
    //         return f;
    //     }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long[] earliestActivationTimes(int n, int[][] egs, int [] a) {
        //     this.n = n; this.a = a; 
        //     g = new ArrayList [n];
        //     Arrays.setAll(g, z -> new ArrayList<int []>());
        //     // ins = new int [n];
        //     for (int [] e : egs) {
        //         int u = e[0], v = e[1], w = e[2];
        //         g[u].add(new int [] {v, w});
        //         // // 【TODO：】【BUG：】这里存在一个【BUG：】
        //         // --a[v];
        //     }
        //     f = new long [n];
        //     Arrays.fill(f, -1l);
        //     vis = new boolean [n];
        //     f[0] = 0; a[0] = 0;
        //     dfs0(0, -1);
        //     dfs(0, 0, -1);
        //     for (int i = 1; i < n; i++)
        //         if (a[i] > 0 && f[i] != -1l)
        //             f[i] = -1l;
        //     f[0] = 0;
        //     return f;
        // }
        // List<int []> [] g;
        // boolean [] vis;
        // long [] f; 
        // int n; int [] a;
        // void dfs0(int u, int p) {
        //     if (p != -1) a[u]--;
        //     if (a[u] <= 0) {
        //         if (vis[u]) return ;
        //         vis[u] = true;
        //         for (int [] e : g[u])
        //             dfs0(e[0], u);
        //     }
        // }
        // void dfs(int u, int t, int p) {
        //     // if (vis[u] && a[u] == 0) return ;
        //     // vis[u] = true;
        //     // --a[u];
        //     if (a[u] <= 0) {
        //         f[u] = (f[u] == -1 ? t : (a[u] == 0 ? Math.max(f[u], t) : Math.min(f[u], t)));
        //         System.out.println();
        //         System.out.println("u: " + u + " " + "t: " + t + " p: " + p + " " + "f[u]: " + f[u]);
        //         // 【叶子节点】
        //         if (g[u].size() == 0 || vis[u]) 
        //             return;
        //         vis[u] = true;
        //         for (int [] e : g[u]) {
        //             int v = e[0], d = e[1];
        //             dfs(v, t+d, u);
        //         }
        //     } else f[u] = (f[u] == -1 ? t : (a[u] < 0 ?  Math.min(f[u], t) : (a[u] == 0 ? Math.max(f[u], t) : -1)));
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public String[] assignUmbrella(int[] a) {
        //     int n = a.length, l = 0, r = 0;;
        //     String ali = "Alice", bob = "Bob", non = "None";
        //     String [] f = new String [n];
        //     for (int i = 0; i < n; i++) {
        //         if (a[i] == 0) {
        //             f[i] = non;
        //             continue;
        //         }
        //         if (i < n-1 && a[i] == a[i+1]) {
        //             if (l <= r) {
        //                 f[i] = ali;
        //                 l++;
        //             } else {
        //                 f[i] = bob;
        //                 r++;
        //             }
        //         } else  {
        //             f[i] = bob;
        //             r++;
        //         }
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int minRange(int a, int b, int c) {
        //     int [] f = new int [] {a, b, c};
        //     Arrays.sort(f);
        //     return Math.min(f[2]-f[0], f[1]);
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int findMirrorException(int[] a) {
        //     int n = a.length;
        //     Set<Integer> s = new HashSet<>(Arrays.stream(a).boxed().collect(Collectors.toList()));
        //     for (int v : a) {
        //         int r = Integer.parseInt(new StringBuilder(String.valueOf(v)).reverse().toString());
        //         if (!s.contains(r)) return v;
        //     }
        //     return -1;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // static final int mod = (int)1e9 + 7;
        // public int countValidStrings(int n, int k) {
        //     long [] f = new long [k+1]; // twoSix
        //     long [] g = new long [k+1];// twoFive
        //     f[0] = g[0] = 1;
        //     for (int i = 1; i < k+1; i++) {
        //         f[i] = f[i-1] * 26 % mod;
        //         g[i] = g[i-1] * 25 % mod;
        //     }
        //     long r = f[k] * fastPow(g[k], (n- k)/k) % mod;
        //     r = r * (g[n % k]) % mod;
        //     return (int)r;
        // }
        // long fastPow(long base, long pow) {
        //     long f = 1l;
        //     while (pow > 0) {
        //         if ((pow & 1) == 1)
        //             f = (f * base) % mod;
        //         pow >>= 1;
        //         base = (base * base) % mod;
        //     }
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // TLE TLE TLE
        // public long maxRevenue(int[] a, int[] b, int d, int mul) {
        //     int n = a.length, j = 0;
        //     long [][] f = new long [n][3];
        //     long [][] g = new long [n][2];
        //     int [] l = new int [n], r = new int [n];
        //     int [] ll = new int [n], rr = new int [n];
        //     Arrays.fill(l, -1); Arrays.fill(ll, -1);
        //     for (int i = 1; i < n; i++) {
        //         if (a[i] - a[i-1] >= d) l[i] = i-1;
        //         else {
        //             j = i-2;
        //             while (j >= 0 && a[i] - a[j] < d) --j;
        //             l[i] = j;
        //         }
        //         if (a[i] - a[i-1] >= 2 * d) ll[i] = i-1;
        //         else {
        //             j = i-2;
        //             while (j >= 0 && a[i] - a[j] < 2 * d) --j;
        //             ll[i] = j;
        //         }
        //     }
        //     Arrays.fill(r, -1); Arrays.fill(rr, -1);
        //     r[n-1] = rr[n-1] = n;
        //     for (int i = n-2; i >= 0; i--) {
        //         if (a[i+1] - a[i] >= d) r[i] = i+1;
        //         else {
        //             j = i+2;
        //             while (j < n && a[j] - a[i] < d) ++j;
        //             r[i] = j;
        //         }
        //         if (a[i+1] - a[i] >= 2 * d) rr[i] = i+1;
        //         else {
        //             j = i+2;
        //             while (j < n && a[j] - a[i] < 2 * d) ++j;
        //             rr[i] = j;
        //         }
        //     }
        //     for (int i = 0; i < n; i++) {
        //         if (i == 0) {
        //             f[i][1] = (long)b[i];
        //             continue;
        //         }
        //         f[i][0] = Math.max(f[i-1][0], f[i-1][1]);
        //         f[i][1] = (long)b[i] + (l[i] == -1 ? 0 : Math.max(f[l[i]][0], f[l[i]][1])); 
        //     }
        //     for (int i = n-1; i >= 0; i--) {
        //         if (i == n-1) {
        //             g[i][1] = b[i];
        //             continue;
        //         }
        //         g[i][0] = Math.max(g[i+1][0], g[i+1][1]);
        //         g[i][1] = (long)b[i] + (r[i] == n ? 0 : Math.max(g[r[i]][0], g[r[i]][1]));
        //     }
        //     // 不建立大站，最大利润
        //     long max = Math.max(f[n-1][0], f[n-1][1]);
        //     // 遍历：【当前下标 i 建立大站】可能的最大利润
        //     // 【TODO：】感觉几乎。。不需要遍历重复利润；如果利润单一。。能否只遍历几个？？
        //     // 【TODO：】感觉这里涉及：把某个【普通站 ==> 改建成大站】的投资利润收获 Queue<Long> q = new PriorityQueue<>(); 相关的东西。。
        //     for (int i = 0; i < n; i++) {
        //         int ii = ll[i], jj = rr[i];
        //         if (i == 0) {
        //             f[i][2] = (long)b[i] * mul + (jj == n ? 0 : Math.max(g[jj][0], g[jj][1]));
        //         } else if (i == n-1) {
        //             f[i][2] = (long)b[i] * mul + (ii == -1 ? 0 : Math.max(f[ii][0], f[ii][1]));
        //         } else 
        //             f[i][2] =  (long)b[i] * mul
        //                 + (ii == -1 ? 0 : Math.max(f[ii][0], f[ii][1]))
        //                 + (jj == n ? 0 : Math.max(g[jj][0], g[jj][1]));
        //     }
        //     for (int i = 0; i < n; i++)
        //         max = Math.max(max, f[i][2]);
        //     return max;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int candyDistribution(int a, int c) {
        //     int r = 0, x = 4, y = 8;
        //     c += 1;
        //     while (a+c != 0) {
        //         System.out.println("r: " + r);
        //         System.out.println("a: " + a + " " + "c: " + c + " " + "y: " + y);
        //         if (c <= y || a <= x && c <= y || a+c <= x+y) return r;
        //         c -= y;
        //         if (a <= x) {
        //             c -= x - a;
        //             if (c <= 0) return r;
        //             y = 12;
        //             a = 0;
        //             x = 0;
        //         } else if (a > x) 
        //             a -= x;
        //         r += 5;
        //     }
        //     return -1;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public String decryptMessage(String S) {
        //     String [] a = S.split(" ");
        //     int n = a.length;
        //     StringBuilder f = new StringBuilder("");
        //     for (int i = 0; i < n; i++) {
        //         f.append(getOri(a[i]));
        //         if (i < n-1)
        //             f.append(" ");
        //     }
        //     return f.toString();
        // }
        // String getOri(String S) {
        //     String [] a = S.split("#");
        //     int v = Integer.parseInt(a[1]) % 26;
        //     char [] s = a[0].toCharArray();
        //     for (int i = 0; i < s.length; i++) {
        //         if (s[i] - 'a' < v)
        //             s[i] = (char)(s[i] + (int)((long)26 * 39000000 - v) % 26);
        //         else
        //             s[i] = (char)(s[i] - v);
        //     }
        //     return new String(s);
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，这个破烂题目的思路，混乱不清。。。。        
        // public int longestMirrorSubsequence(int[] a) {
        //     int n = a.length, l = 1, r = n; this.a = a;
        //     f = new int [n];
        //     f[0] = a[0];
        //     for (int i = 1; i < n; i++) 
        //         f[i] = f[i-1] + a[i];
        //     // 【二分查找】
        //     while (l <= r) {
        //         int m = (l + r) / 2;
        //         if (isPossible(m)) {
        //             l = m;
        //         } else r = m-1;
        //     }
        //     return l;
        // }
        // int [] f; int [] a;
        // boolean isPossible(int l, int [] a) {
        //     int n = l / 2;
        //     if (l == a.length) {
        //         if (l % 2 == 1)
        //             return f[l/2-1] * 2 == f[l-1] - a[l/2];
        //         else return f[l/2] * 2 == f[l-1];
        //     }
        //     // 想要暴力【2^N】但是[N=(1,50)] 一定会超时。。。
        //     // 【线段树】：（前缀和数组 f）的区间【最小值、最大值】作为二分查找的边界，嵌套二分查找
        //     // 【线段树】：（前缀和数组 f）的区间的（左右端点）由 l 来决定
        //     // 把问题简化，【a[i]=(-20,20)】
        //     int i = -20 * n, j = 20 * n;
        //     while (i <= j) {
        //         int m = (i + j) / 2;
        //         if (isisPossiblePossible(m, n, l))
        //             return true;
        // // 有正数，有负数、没有【有序。。。数组】也就没有二分查找的偏移查找方向。。。。
        //     }
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 亲爱的表哥的活宝妹，觉得这个破烂题目太恶心人了。。。亲爱的表哥的活宝妹人，今天下午不想再写了。。。亲爱的表哥的活宝妹，今天晚上再接着写
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] rearrangeArray(int[] a, long k) {
        //     // Arrays.sort(a); // 【升序排列】
        //     System.out.println(Arrays.toString(a));
        //     int n = a.length, idx = -1;
        //     long [] f = new long [n+1];
        //     Set<Long> s = new HashSet<>();
        //     for (int i = 0; i < n; i++) {
        //         f[i+1] = f[i] + (long)a[i];
        //         if (f[i+1] == k)
        //             idx = i;
        //         if (idx == -1)
        //             s.add(f[i+1]);
        //     }
        //     if (f[n] == k) return new int [0];
        //     if (idx == -1) return a;
        //     System.out.println("idx: " + idx);
        //    //  遍历：找一个【合法的数： a[i] 放在下标 0, 不会导致任何 a[0,idx+1] 的前缀和 = k] 的数，放在下标 0 就可以了
        //     for (int i = idx+1; i < n; i++) {
        //         System.out.println("i: " + i + " " + "((long)a[i] == k): " + ((long)a[i] == k));
        //         if ((long)a[i] > k || (long)a[i] < k && !s.contains(k - a[i])) {
        //             int v = a[i];
        //             for (int j = i; j >= 1; j--) 
        //                 a[j] = a[j-1];
        //             a[0] = v;
        //             return a;
        //         } else if ((long)a[i] == k) {
        //             int v = a[i];
        //             for (int j = i; j > idx; j--) 
        //                 a[j] = a[j-1];
        //             a[idx] = v;
        //             return a;
        //         }
        //     }
        //     return new int [0];
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] simulateArray(int[] a, int k) {
        //     int n = a.length;
        //     int [] f = Arrays.copyOf(a, n);
        //     while (k > 0) {
        //         for (int i = 0; i < n; i++) {
        //             if (i > 0 && a[i] > a[i-1]) f[i] += 1;
        //             if (i < n-1 && a[i] <= a[i+1]) f[i] -= 1;
        //         }
        //         a = Arrays.copyOf(f, n);
        //         // Arrays.fill(f, 0); // 这里写错了
        //         --k;
        //     }
        //     return a;
        // }        

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 像是个【多源头 BFS】
        // // 亲爱的表哥的活宝妹，感觉：思路是清晰透彻的，但是不知道哪里细节写纸了。。。晚点儿再看这个破烂题目 
        // int [][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        // public int minStepsToTarget(int[][] a, int[] b) {
        //     int m = a.length, n = a[0].length;
        //     Set<int []> s = new HashSet<>();
        //     for (int i = 0; i < n; i++) {
        //         // 【第 1 行：上 Up 开口】
        //         if ((a[0][i] & 1) == 1) s.add(new int [] {i, 0});
        //         // 【第 m-1 行：下 down 开口】
        //         if ((a[m-1][i] & 4) > 0) s.add(new int [] {(m-1) * n + i, 2});
        //     }
        //     for (int i = 0; i < m; i++) {
        //         // 【第 1 列：左 Left 开口】
        //         if ((a[i][0] & 8) > 0) s.add(new int [] {i * n, 3});
        //         // 【第 n-1 列：右 Right 开口】
        //         if ((a[i][n-1] & 2) > 0) s.add(new int [] {i * n + n-1, 1});
        //     }
        //     boolean [][] f = new boolean [m * n][4];
        //     ArrayDeque<int []> q = new ArrayDeque<>();
        //     for (int [] v : s) {
        //         q.offerFirst(new int [] {v[0], v[1], 1});
        //         f[v[0]][v[1]] = true;
        //     }
        //     while (!q.isEmpty()) {
        //         int [] idx = q.pollLast();
        //         int i = idx[0] / n, j = idx[0] % n, v = a[i][j], p = idx[1];
        //         if (i == b[0] && j == b[1]) return idx[2];
        //         for (int d = 0; d < 4; d++) {
        //             if ((v & ( 1 << d )) > 0 && d != p) {
        //                 int x = i + dirs[d][0], y = j + dirs[d][1];
        //                 if (x < 0 || x >= m || y < 0 || y >= n || f[x * n + y][d]) continue;
        //                 q.offerFirst(new int [] {x*n+y, d, idx[2]+1});
        //             } 
        //         }
        //     }
        //     return -1;
        // }
 
        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 【暴力】：数据规模狠小，感觉暴力，好像可行一样。。。。
        // boolean isValid((int ] a) {
        //     for (int i = 0; i < a.length; i++)
        //         if (a[i] != i) return false;
        //     return true;
        // }
        // public int sortArray(int[] a, int[] g, int[] b) {
        //     if (isValid(a)) return 0;
        //     int n = a.length, m = g.length;
        //     // 【暴力】：遍历所有的可能性, 选择与不选择，某个下标的可能性；
        //     // 【TODO：】但是，选择某个下标的（时间先后顺序，与、次数） mattters....
        //     for (int i = 1; i < (1 << m); i++) {
        //     }
        //     // List<int []> l = new ArrayList<>();
        //     // for (int i = 0; i < n; i++)
        //     //     l.add(new int [] {g[i], i});
        //     // Collections.sort(l, (x, y)->l.get(x)[0] - l.get(y)[0]);
        //     // System.out.println("l.size(): " + l.size());
        //     // System.out.println(Arrays.toString(l.toArray()));
        //     // Integer [] f = IntStream.range(0, n).boxed().toArray(Integer[]::new);
        //     // Arrays.sort(f, (x, y)->a[x] - a[y]);
        //     // System.out.println(Arrays.toString(f));
        //     // 想要 2 种可能的方向：【自右向左，自大到小】，或是完全相反
        //     // 【TODO：】局限 2 个极端方向，可能漏掉全避最优解。。。。
        //     // for (int i = n-1; i >= 0; i--) {
        //     //     int idx = f[i];
        //     //     if (idx == i) continue;  // 【当前下标 i】完全到位，不需要动
        //     // }
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int longestGoodSubsequence(int[] a) {
        //     int n = a.length;
        //     int [] f = new int [n]; Arrays.fill(f, 1);
        //     Set<Integer> s = new HashSet<>(List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97));
        //     for (int i = 1; i < n; i++) 
        //         for (int j = i-1; j >= 0; j--) 
        //             if (s.contains(Math.abs(i - j)))
        //                 f[i] = Math.max(f[i], f[j] + 1);
        //     return Arrays.stream(f).max().getAsInt();
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public long countPairs(int[] a, int d) {
        //     int n = a.length;
        //     int [] f = new int [n];
        //     Map<Integer, List<Integer>> m = new HashMap<>();
        //     for (int i = 0; i < n; i++) {
        //         f[i] = getDigitsSum(a[i]);
        //         m.computeIfAbsent(f[i], z -> new ArrayList<>()).add(i);
        //     }
        //     long r = 0;
        //     for (List<Integer> li : m.values()) 
        //         r += getCnts(li, d);
        //     return r;
        // }
        // long getCnts(List<Integer> l, int d) {
        //     int n = l.size();
        //     long f = 0;
        //     if (n == 1) return f;
        //     for (int i = 0; i < n-1; i++) {
        //         int j = Collections.binarySearch(l, l.get(i)+d);
        //         if (j >= 0) f += (long)(n - j);
        //         else {
        //             int idx = -1 * j - 1;
        //             if (idx >= n) continue;
        //             else f += (long)(n - idx);
        //         }
        //     }
        //     return f;
        // }
        // int getDigitsSum(int v) {
        //     char [] s = String.valueOf(v).toCharArray();
        //     int f = 0;
        //     for (char c : s)
        //         f += c-'0';
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int longestGoodSubsequence(int[] a) {
        //     int n = a.length;
        //     int [] f = new int [n]; Arrays.fill(f, 1);
        //     for (int i = 1; i < n; i++) 
        //         for (int j = i-1; j >= 0; j--) 
        //             if (isPrime(Math.abs(a[i] - a[j]))) 
        //                 f[i] = Math.max(f[i], f[j] + 1);
        //     return Arrays.stream(f).max().getAsInt();
        // }
        // boolean isPrime(int v) {
        //     if (v < 2) return false;
        //     if (v == 2) return true;
        //     if (v % 2 == 0) return false;
        //     for (int i = 3; i * i <= v; i += 2)
        //         if (v % i == 0) return false;
        //     return true;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int[] balancedSplits(String S, String[] qs) {
        //     n = S.length(); s = S.toCharArray();
        //     int o = qs.length; 
        //     g = new ArrayList [26];
        //     Arrays.setAll(g, z -> new ArrayList<Integer>());
        //     for (int i = 0; i < n; i++)
        //         g[s[i]-'a'].add(i);
        //     TreeMap<String, List<Integer>> m = new TreeMap<>();
        //     for (int i = 0; i < o; i++) {
        //         System.out.println("qs[i]: " + qs[i] + " " + "i: " + i);
        //         m.computeIfAbsent(qs[i], z -> new ArrayList<>()).add(i);
        //         // m.put(qs[i], i);
        //     }
        //     int [] f = new int [o];
        //     Iterator<Map.Entry<String, List<Integer>>> it = m.entrySet().iterator();
        //     while (it.hasNext()) {
        //         Map.Entry<String, List<Integer>> en = it.next();
        //         String k = en.getKey(); //int i = en.getValue();
        //         List<Integer> i = en.getValue();
        //         if (k.charAt(0) == k.charAt(1)) {
        //             // f[i] = (g[k.charAt(0)-'a'].size() != 1 ? g[k.charAt(0)-'a'].get(0) : -1); // 写得不对
        //             int j = k.charAt(0)-'a';
        //             System.out.println("k: " + k + " " + "g[j].size(): " + g[j].size() + " i: " + i); // <<<<<<<<<<<<<<<<<<<<
        //             if (g[j].size() > 1) {
        //                 for (int vi : i) 
        //                     f[vi] = g[j].get(0);
        //                 // f[i] = g[j].get(0);
        //             } else if (g[j].size() == 1) {
        //                 for (int vi : i) 
        //                     f[vi] = -1;
        //                 // f[i] = -1;
        //             }
        //             // else (g[j].size() == 0) f[i] = 0; // 这行不用写
        //         } else
        //             // f[i] = getMinIdx(k.charAt(0)-'a', k.charAt(1)-'a');
        //             for (int vi : i) 
        //                 f[vi] = getMinIdx(k.charAt(0)-'a', k.charAt(1)-'a');
        //     }
        //     return f;
        // }
        // List<Integer> [] g; char [] s;
        // int n;
        // int valid(int distCnts, int l, int r) {
        //     int [] f = new int [r+1]; // [00000]
        //     Queue<Integer> q = new PriorityQueue<>((x, y)->g[x].get(f[x]) - g[y].get(f[y]));
        //     for (int i = l; i <= r; i++)
        //         if (g[i].size() > 0)
        //             q.offer(i);
        //     if (q.size() == 0) return 0;
        //     Set<Integer> s = new HashSet<>();
        //     int p = -1, pi = -1, vCnts = distCnts;
        //     while (!q.isEmpty()) {
        //         while (distCnts > 0 && !q.isEmpty()) {
        //             int i = q.poll(); pi = i;
        //             if (!s.contains(i))
        //                 distCnts--;
        //             s.add(i);
        //             p = g[i].get(f[i]); // 遍历的、最后一个字符的下标
        //             f[i]++;
        //             if (f[i] < g[i].size())
        //                 q.offer(i);
        //         }
        //         // distCnts == 0
        //         if (q.size() == vCnts)
        //             return p;
        //         while (!q.isEmpty() && distCnts == 0) {
        //             int i = q.poll();
        //             // pi = i;
        //             if (!s.contains(i))
        //                 return -1;
        //             p = g[i].get(f[i]); // 遍历的、最后一个字符的下标
        //             f[i]++;
        //             if (f[i] < g[i].size())
        //                 q.offer(i);
        //             else if (q.size() == vCnts)
        //                 return p;
        //         }
        //     }
        //     return -1;
        // }
        // int getMinIdx(int l, int r) {
        //     int ans = -1;
        //     // 【TODO：】990/1000 passed 最后几个特殊例子，小细节，不想再写了
        //     // if (r - l == 1 && (g[l].size() == 1 || g[r].size() == 1)) {
        //     //     int i = 0;
        //     //     if (g[l].size() == 1) i = g[l].get(0);
        //     //     else i = g[r].get(0);
        //     //     if (g[l].size() == 1 && (i < g[r].get(0) || i > g[r].get(g[r].size()-1)))
        //     //         return (i < g[r].get(0) ? i : i-1);
        //     //     if (g[r].size() == 1 && (i < g[l].get(0) || i > g[l].get(g[l].size()-1)))
        //     //         return (i < g[l].get(0) ? i : i-1);
        //     // } 
        //     int m = (r - l + 1) / 2 + (r - l + 1) % 2;
        //     for (int i = 1; i <= (r-l+1); i++) {
        //         int v = valid(i, l, r);
        //         if (v >= 0) return v;
        //     }
        //     return -1;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int countSubarrays(int[] a) {
        //     int n = a.length, f = 0;
        //     Map<Integer, Integer> m = new HashMap<>();
        //     for (int v : a)
        //         m.put(v, m.getOrDefault(v, 0)+1);
        //     for (int v : m.values()) 
        //         f += (v >= 2 ? v-1 : 0);
        //     return f;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // public int calculateScore(String T, String S, int[] a) {
        //     int n = S.length(), r = 0; char [] s = S.toCharArray();
        //     int [] f = new int [26];
        //     for (char c : T.toCharArray()) 
        //         f[c-'a']++;
        //     for (int i = 0; i < n; i++) 
        //         r += Math.min(f[s[i]-'a'], a[i]);
        //     return r;
        // }

        // // 【亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹，就是一定要、一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
        // // 999/1000 passed ...
        // static final int mod = (int)1e9 + 7;
        // public int countGoodArrays(int[] a) {
        //     n = a.length; this.a = a;
        //     if (n == 1) return a[0];
        //     // if (Arrays.stream(a).distinct().count() == 1) return a[0];
        //     int max = Arrays.stream(a).max().getAsInt();
        //     f = new Integer [n][max+1];
        //     int r = dfs(0, -1);
        //     return r;
        // }
        // Integer [][] f;
        // int n; int [] a;
        // int dfs(int i, int j) { // j: 前一位取值为 j 
        //     if (i >= n) return 0;
        //     if (j != -1 && f[i][j] != null) return f[i][j];
        //     // if (j != -1 && (a[i] < j-1 || a[i] > j+1)) return 0;
        //     if (j != -1 && a[i] < j-1) return 0;
        //     // [1, a[i]]
        //     if (i == n-1) {
        //         if (a[i] == j-1) return f[i][j] = 1;
        //         else if (a[i] == j) return f[i][j] = (j == 1 ? 1 : 2);
        //         else return f[i][j] = (j == 1 ? 2 : 3);
        //     }
        //     long r = 0;
        //     if (i == 0) {
        //         for (int k = 1; k <= a[i]; k++) 
        //             r = (r + dfs(i+1, k)) % mod;
        //     } else {
        //         for (int k = Math.max(1, j-1); k <= Math.min(j+1, a[i]); k++) 
        //             r = (r + dfs(i+1, k)) % mod;
        //     }
        //     if (j != -1) f[i][j] = (int)r;
        //     return (int)r;
        // }
    }
        // 亲爱的表哥的活宝妹，任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！ 
    public static void main (String[] args) { 
        Solution s = new Solution (); 

        int []  a = new int []  {8, 6};
        System.out.println(Arrays.toString(a));

        long r = s.countGoodArrays(a);
        System.out.println("r: " + r);
    }
}
// ListNode head = new ListNode(a0]);    
// head.buildList(head, a);
// head.printList(head);
// TreeNode rr = new TreeNode(a[0]);
// rr.buildTree(rr, a);
// rr.levelPrintTree(rr);
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】
// 【爱表哥，爱生活！！！任何时候，亲爱的表哥的活宝妹就是一定要,一定会嫁给活宝妹的亲爱的表哥！！！爱表哥，爱生活！！！】