package mz.co.water.security;

import mz.co.water.entity.*;
import mz.co.water.entity.enums.RoleEnum;
import mz.co.water.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner
{
	private final IUserAccountRepository users;
	private final ICompanySettingsRepository settings;
	private final ITariffRepository tariffs;
	private final PasswordEncoder encoder;

	public DataInitializer(IUserAccountRepository u, ICompanySettingsRepository s, ITariffRepository t, PasswordEncoder e)
	{
		users = u;
		settings = s;
		tariffs = t;
		encoder = e;
	}

	@Override
	@Transactional
	public void run(String... args)
	{
		if (users.findByUsername("admin") == null)
		{
			UserAccountEntity u = new UserAccountEntity();
			u.setName("Administrador");
			u.setUsername("admin");
			u.setPassword(encoder.encode("admin123"));
			u.setRole(RoleEnum.ADMIN);
			u.setActive(true);
			users.save(u);
		}
		if (settings.findAll().isEmpty())
		{
			CompanySettingsEntity s = new CompanySettingsEntity();
			s.setName("ÁGUAS MACUÁCUA");
			s.setAddress("Bairro de Phafene – Maluana | Moçambique");
			s.setNuit("101 625 974");
			s.setPhone("84 45 59 109 / 86 45 59 109");
			s.setLateFeePercentage(new BigDecimal("20"));
			s.setDueDays(15);
			settings.save(s);
		}
		if (tariffs.findActive() == null)
		{
			TariffEntity t = new TariffEntity();
			t.setDescription("Tarifa actual");
			t.setUnitPrice(new BigDecimal("70"));
			t.setMinimumBillable(new BigDecimal("5"));
			t.setValidFrom(LocalDate.now());
			t.setActive(true);
			tariffs.save(t);
		}
	}
}
