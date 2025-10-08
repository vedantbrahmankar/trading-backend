//package com.stock.config;
//
//import org.hibernate.boot.MetadataBuilder;
//import org.hibernate.boot.spi.MetadataBuilderContributor;
//import org.hibernate.usertype.UserType;
//import org.hibernate.type.descriptor.java.JavaType;
//import org.hibernate.type.descriptor.jdbc.JdbcType;
//import com.stock.modal.User;
//
//import java.io.Serializable;
//import java.sql.Types;
//
//public class Hiber implements MetadataBuilderContributor {
//
//    @Override
//    public void contribute(MetadataBuilder metadataBuilder) {
//        // Register the type using the simpler approach that works with Spring Boot 3.x
//        metadataBuilder.applyBasicType(
//            new UserTypeAdapter(),
//            "userType"
//        );
//    }
//
//    public static class UserTypeAdapter implements UserType<User> {
//        
//        @Override
//        public Class<User> returnedClass() {
//            return User.class;
//        }
//        
//        @Override
//        public int getSqlType() {
//            return Types.VARCHAR;
//        }
//        
//        // Implement other required methods...
//        @Override
//        public User nullSafeGet(java.sql.ResultSet rs, int position, 
//                              org.hibernate.engine.spi.SharedSessionContractImplementor session, 
//                              Object owner) throws java.sql.SQLException {
//            // Implement your retrieval logic
//            return null;
//        }
//        
//        @Override
//        public void nullSafeSet(java.sql.PreparedStatement st, User value, int index,
//                               org.hibernate.engine.spi.SharedSessionContractImplementor session)
//            throws java.sql.SQLException {
//            // Implement your storage logic
//        }
//
//		@Override
//		public boolean equals(User x, User y) {
//			// TODO Auto-generated method stub
//			return false;
//		}
//
//		@Override
//		public int hashCode(User x) {
//			// TODO Auto-generated method stub
//			return 0;
//		}
//
//		@Override
//		public User deepCopy(User value) {
//			// TODO Auto-generated method stub
//			return null;
//		}
//
//		@Override
//		public boolean isMutable() {
//			// TODO Auto-generated method stub
//			return false;
//		}
//
//		@Override
//		public Serializable disassemble(User value) {
//			// TODO Auto-generated method stub
//			return null;
//		}
//
//		@Override
//		public User assemble(Serializable cached, Object owner) {
//			// TODO Auto-generated method stub
//			return null;
//		}
//        
//        // Other required methods (deepCopy, replace, etc.)
//    }
//}

package com.stock.config;

import org.hibernate.boot.MetadataBuilder;
import org.hibernate.boot.spi.MetadataBuilderContributor;
import org.hibernate.type.descriptor.WrapperOptions;
import org.hibernate.type.descriptor.java.JavaType;
import org.hibernate.type.descriptor.jdbc.JdbcType;
import org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.stock.modal.User;
import java.sql.Types;

@Configuration
public class Hiber implements MetadataBuilderContributor {

    @Override
    public void contribute(MetadataBuilder metadataBuilder) {
        // No need for explicit discriminator methods in Hibernate 6.x
        // The mere implementation of this interface helps with type resolution
    }

    @Bean
    public JavaType<User> userJavaType() {
        return new JavaType<User>() {
            @Override
            public Class<User> getJavaTypeClass() {
                return User.class;
            }

            @Override
            public JdbcType getRecommendedJdbcType(JdbcTypeIndicators indicators) {
                return indicators.getJdbcType(Types.VARCHAR);
            }

			@Override
			public User fromString(CharSequence string) {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public <X> X unwrap(User value, Class<X> type, WrapperOptions options) {
				// TODO Auto-generated method stub
				return null;
			}

			@Override
			public <X> User wrap(X value, WrapperOptions options) {
				// TODO Auto-generated method stub
				return null;
			}

            // Implement other required methods...
        };
    }
}