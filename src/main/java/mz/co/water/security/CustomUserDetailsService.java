package mz.co.water.security;
import mz.co.water.entity.UserAccountEntity; import mz.co.water.repository.IUserAccountRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class CustomUserDetailsService implements UserDetailsService{
 private final IUserAccountRepository repository; public CustomUserDetailsService(IUserAccountRepository r){repository=r;}
 @Override @Transactional(readOnly=true) public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
  UserAccountEntity u=repository.findByUsername(username);
  if(u==null||!Boolean.TRUE.equals(u.getActive())) throw new UsernameNotFoundException("Utilizador nao encontrado");
  return new User(u.getUsername(),u.getPassword(),List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole().name())));}
}
