package tech.mhuang.pacebox.core.area;

import tech.mhuang.pacebox.core.util.CollectionUtil;

import java.util.Comparator;
import java.util.List;

/**
 * 区域工具类
 *
 * @author mhuang
 * @since 1.1.2
 */
public class AreaUtil {

    /**
     * 区域处理
     *
     * @param address  处理的地址
     * @param areaList 区域列表
     * @param <T>      区域其他相关数据
     * @return 处理结果
     */
    public static <T> Area<T> process(final String address, List<Area<T>> areaList) {
        //匹配到省、可能会出现多个省的情况
        List<Area<T>> provinceList = areaList.stream().filter(areaInfo -> areaInfo.getCode().endsWith("0000") && address.contains(areaInfo.getName())).toList();
        if (CollectionUtil.isEmpty(provinceList)) {
            //没有匹配到省获取市
            List<Area<T>> cityList = areaList.stream().filter(areaInfo -> areaInfo.getParentCode() != null && areaInfo.getCode().endsWith("00") && address.contains(areaInfo.getName())).toList();

            if (CollectionUtil.isEmpty(cityList)) {
                return null;
            }
            return areaList.stream().filter(areaInfo ->
                    cityList.stream().anyMatch(city -> !city.getCode().equals(areaInfo.getCode()) &&
                            city.getCode().equals(areaInfo.getCode().substring(0, 4) + "00") &&
                            address.contains(areaInfo.getName()))
            ).findFirst().orElse(cityList.getFirst());

        } else {
            //取出匹配到省下市的和县/区
            List<Area<T>> cityAreaList = areaList.stream().filter(areaInfo ->
                    provinceList.stream().anyMatch(province -> areaInfo.getParentCode() != null
                            && province.getCode().equals(areaInfo.getCode().substring(0, 2) + "0000")
                            && address.contains(areaInfo.getName()))
            ).toList();
            if (cityAreaList.isEmpty()) {
                return null;
            } else {
                return cityAreaList.stream().max(Comparator.comparing(Area<T>::getCode)).get();
            }
        }
    }
}
