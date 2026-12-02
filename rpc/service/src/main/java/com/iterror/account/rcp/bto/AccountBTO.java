package com.iterror.account.rcp.bto;

import com.iterror.account.rcp.common.BaseBTO;
import lombok.Data;

@Data
public class AccountBTO extends BaseBTO {

    private long userId;
    private long gold;
    private long point;
}
