# Retrospective: Examit - Iteration 3

## Discuss a part of your project that has not been as successful as you would have liked, and how it can be improved in this iteration. Determine concrete (and realistic) ways of improvement, and decide how its success will be evaluated at the end of the iteration (measurable and objective).
One part of the project that hasn’t been as successful as we would have liked is the integration of HSQLDB. During the previous iteration, we encountered numerous issues with the database that severely hindered our progress. The most frequent problems included insertion failures, casting violations, and occasional stability issues that resulted in unexpected crashes or failures. These errors were especially frustrating since we had intended to use the database to support key features, and its unreliability prevented us from moving forward with crucial development tasks. The integration of HSQLDB was supposed to enable us to proceed with writing integration tests and further develop the application. However, due to the recurring instability, we were unable to fully implement and test the database interactions, which significantly delayed the entire process.

Our primary expectation for this iteration was to stabilize the HSQLDB so we could continue with other aspects of the project, such as writing the necessary integration tests. Without a working database, our ability to validate and test the core functionality of the application was compromised, affecting the development timeline and overall progress. We had hoped to resolve these issues and begin testing the application’s features with a stable database setup, but the unpredictability of HSQLDB prevented us from making meaningful progress. As a result, we decided to shift our focus to resolving the database instability before proceeding further.

To address the issues with HSQLDB, our top priority in this iteration is to stabilize the database and ensure it functions as expected. This involves tackling the insertion errors and casting violations, which may require reviewing the database schema and ensuring proper data type mappings. Additionally, if the current version of HSQLDB continues to cause problems, we will explore options like upgrading to a newer version of the database or adjusting its configuration settings to improve stability. We are committed to resolving these issues early in the iteration to prevent further delays and ensure that the database is functioning properly for subsequent development.

At the same time, we have decided to use Mockito as a temporary solution to continue making progress. By mocking the HSQLDB dependency, we can begin writing integration tests without relying on the real database, which allows us to test key interactions and validate functionality even before the database issues are fully resolved. This will also enable us to continue working on other tasks without further interruptions. Once the HSQLDB issues are addressed, we will transition to using the actual database for our integration tests. Success in this area will be measured by the completion of the database stabilization process, with all major database interactions running smoothly, without errors, and without any data integrity issues.

In addition to resolving the database issues, we will focus on writing integration tests based on the mocked database interactions. By the end of the iteration, we aim to have at least 70% of the planned integration tests written and executed, using Mockito to simulate interactions with the database. Once the real HSQLDB is stable, we will replace the mock interactions with actual database queries to ensure everything is functioning as expected. We will also hold regular team meetings to track progress, identify blockers, and ensure alignment on the action plan. These meetings will help us stay on track and resolve any issues quickly, without further delays.

At the end of the iteration, we will evaluate our success based on the stabilization of HSQLDB, the successful execution of Mockito-based tests, and the completion of the integration tests. Additionally, we will assess our team collaboration and the effectiveness of our strategy in overcoming the database issues. This comprehensive approach will help us get back on track and make significant progress in the next iteration.


## Velocity Chart
Here’s a chart showing the project velocity from the last two iterations:
![Velocity Chart](velocity_chart.png)


## Conclusion

