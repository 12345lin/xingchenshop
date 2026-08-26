package com.wmm.api.fallback;

import com.wmm.common.utils.CollUtils;
import com.wmm.api.client.ItemClient;
import com.wmm.api.dto.ItemDTO;
import com.wmm.api.dto.OrderDetailDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.Collection;
import java.util.List;
@Slf4j
public class ItemClientFallbacktory implements FallbackFactory<ItemClient> {

    @Override
    public ItemClient create(Throwable cause) {
        return new ItemClient() {
            @Override
            public List<ItemDTO> queryItemByIds(Collection<Long> ids) {
                log.error("查询商品失败", cause);
                return CollUtils.emptyList();
            }

            @Override
            public void deductStock(List<OrderDetailDTO> items) {
                log.error("扣减失败", cause);
                throw new RuntimeException(cause);
            }
        };
    }
}
