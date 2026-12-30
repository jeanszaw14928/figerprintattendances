package com.arakkhapay.fingerprintattendances.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;

public class PinAuthenticationToken extends AbstractAuthenticationToken{

	private final String pin;
	
	public PinAuthenticationToken(String pin) {
		super(AuthorityUtils.NO_AUTHORITIES);
		this.pin = pin;
		// အစပိုင်းမှာ login မအောင်မြင်သေးကြောင်း သတ်မှတ်တယ်
		setAuthenticated(false);
	}
	// Databaseနဲ့ စစ်ဆေးပြီးမှ login အောင်မြင်ကောင်းသတ်မှတ်
	public PinAuthenticationToken(
			String pin,
			java.util.Collection<? extends org.springframework.security.core.GrantedAuthority> authorities) {
		super(authorities);
		this.pin = pin;
		setAuthenticated(true);
	}
	
	// ဝန်ထမ်းထည့်လိုက်တဲ့ pin ကိုရယူတယ်
	@Override
	public Object getCredentials() {
		return pin;
	}
	// login ဝင်လာတဲ့ Employee Pin ကို ကိုယ်စားပြုရေ
	@Override
	public Object getPrincipal() {
		return pin;
	}
}
