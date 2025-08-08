# Handling Dates Properly with Quarkus and Hibernate Panache

-> https://www.the-main-thread.com/p/quarkus-java-timezone-best-practices
-> https://github.com/myfear/ejq_substack_articles/tree/main/quarkus-timezone-tutorial


In this tutorial, you'll build a Quarkus REST API that stores timestamps in UTC using Hibernate ORM with Panache and returns them in 
the user's preferred time zone. You’ll also learn best practices around date and time handling in Java so you never confuse midnight 
in Berlin with noon in New York again.

## Best Practices
+ Always store dates in UTC in your database
+ Use OffsetDateTime (or ZonedDateTime) in Java to handle time zone data safely
+ Use headers like X-Timezone to let users control how they see dates
+ Set quarkus.hibernate-orm.jdbc.timezone=UTC in your config to enforce UTC at the JDBC level
