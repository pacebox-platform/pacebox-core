package tech.mhuang.pacebox.core.tuple;

import java.io.Serializable;


/**
 * Triple
 *
 * @param <L> 左
 * @param <M> 中
 * @param <R> 右
 * @author mhuang
 * @since 1.1.10
 */
public class Triple<L,M,R> implements Serializable {

    private L left;

    private M middle;

    private R right;

    public static <L,M, R> Triple<L,M, R> of(L left,M middle, R right) {
        Triple<L,M, R> triple = new Triple<>();
        triple.left = left;
        triple.middle = middle;
        triple.right = right;
        return triple;
    }

    public L getLeft() {
        return left;
    }

    public M getMiddle() {
        return middle;
    }

    public R getRight() {
        return right;
    }
}
