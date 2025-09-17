package tech.mhuang.pacebox.core.tuple;

/**
 * Triple
 *
 * @param <L> 左
 * @param <M> 中
 * @param <R> 右
 * @author mhuang
 * @since 1.1.10
 */
public record Triple<L,M,R>(L left,M middle,R right){

    public static <L,M, R> Triple<L,M, R> of(L left,M middle, R right) {
        return new Triple<>(left,middle,right);
    }
}