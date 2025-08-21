/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.thread;

import lombok.extern.slf4j.Slf4j;

@Slf4j
//TODO#1 Runnable interface을 implements(구현) 합니다.
public class CounterHandler implements Runnable{
    private final long countMaxSize;

    private long count;

    public CounterHandler(long countMaxSize) {
        //TODO#2 countMaxSize <=0 이면 IllegalArgumentException()이 발생 합니다.
        if (countMaxSize <= 0){
            throw new IllegalArgumentException("사이즈는 0이하일 수 없습니다.");
        }

        this.countMaxSize = countMaxSize;
        this.count=0;
    }

    @Override
    public void run() {
        /* TODO#3 run method를 구현 합니다.
             - 1초에 한 번식 다음과 같이 출력 됩니다.
             - count 1 ~ 10 까지 출력 됩니다.
            ex) thread:my-thread,count:1 ....
         */

        do {
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }

            count++;

            log.debug("thread-name : {},count : {}",Thread.currentThread().getName(),count);

            // Thread.currentThread() : 이 부분이 현재 객체를 반환하므로
            // main 함수에서 run()을 반환하면 메인 쓰레드가 나오는 것임

        }while (count<countMaxSize);
    }
}
