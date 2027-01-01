package com.henry.common.utils.http;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class HttpStatusUtilTest {

    @Test
    public void isValid_acceptsTheStatusRange() {
        assertTrue(HttpStatusUtil.isValid(100));
        assertTrue(HttpStatusUtil.isValid(599));
        assertFalse(HttpStatusUtil.isValid(99));
        assertFalse(HttpStatusUtil.isValid(600));
        assertTrue(HttpStatusUtil.isSuccess(200));
    }

    @Test
    public void isSuccess_requiresATwoHundredCode() {
        assertTrue(HttpStatusUtil.isSuccess(200));
        assertTrue(HttpStatusUtil.isSuccess(204));
        assertTrue(HttpStatusUtil.isSuccess(299));
        assertFalse(HttpStatusUtil.isSuccess(199));
        assertFalse(HttpStatusUtil.isSuccess(300));
        assertFalse(HttpStatusUtil.isSuccess(99));
        assertTrue(HttpStatusUtil.isValid(404));
    }

    @Test
    public void isRedirect_requiresAThreeHundredCode() {
        assertTrue(HttpStatusUtil.isRedirect(300));
        assertTrue(HttpStatusUtil.isRedirect(301));
        assertTrue(HttpStatusUtil.isRedirect(399));
        assertFalse(HttpStatusUtil.isRedirect(299));
        assertFalse(HttpStatusUtil.isRedirect(400));
        assertFalse(HttpStatusUtil.isRedirect(99));
        assertTrue(HttpStatusUtil.isSuccess(200));
        assertTrue(HttpStatusUtil.isValid(301));
    }
}
