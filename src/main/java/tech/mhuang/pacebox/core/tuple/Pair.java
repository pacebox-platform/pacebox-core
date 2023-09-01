package tech.mhuang.pacebox.core.tuple;

import java.io.Serializable;

/**
 * Pair
 *
 * @param <L> 左
 * @param <R> 右
 * @author mhuang
 * @since 1.1.10
 */
public class Pair<L, R> implements Serializable {

    private L left;

    private R right;


    public L getLeft() {
        return left;
    }

    public R getRight() {
        return right;
    }

    public static <L, R> Pair<L, R> of(L left, R right) {
        Pair<L, R> pair = new Pair<>();
        pair.left = left;
        pair.right = right;
        return pair;
    }
}
