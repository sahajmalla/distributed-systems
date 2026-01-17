# Exercise 9.3 - Circular Dependency Crash Log

## Error Description

The application fails to start due to a circular dependency between `OrderService` and `UserService`.

## Error Message

```
***************************
APPLICATION FAILED TO START
***************************

Description:

The dependencies of some of the beans in the application context form a cycle:

   orderAdapter (field private com.fulda.sahaj.demo.Orders.Facades.OrderFacade com.fulda.sahaj.demo.Orders.Adapters.OrderAdapter.orderFacade)
      ↓
   orderFacade (field private com.fulda.sahaj.demo.Orders.Services.OrderService com.fulda.sahaj.demo.Orders.Facades.OrderFacade.orderService)
┌─────┐
|  orderService (field private com.fulda.sahaj.demo.Users.Services.UserService com.fulda.sahaj.demo.Orders.Services.OrderService.userService)
↑     ↓
|  userService (field private com.fulda.sahaj.demo.Orders.Services.OrderService com.fulda.sahaj.demo.Users.Services.UserService.orderService)
└─────┘


Action:

Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.
```

## Full Error Stack Trace

```
2026-01-17T13:28:51.511+01:00  WARN 53972 --- [demo] [           main] ConfigServletWebServerApplicationContext : Exception encountered during context initialization - cancelling refresh attempt: org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'orderAdapter': Unsatisfied dependency expressed through field 'orderFacade': Error creating bean with name 'orderFacade': Unsatisfied dependency expressed through field 'orderService': Error creating bean with name 'orderService': Unsatisfied dependency expressed through field 'userService': Error creating bean with name 'userService': Unsatisfied dependency expressed through field 'orderService': Error creating bean with name 'orderService': Requested bean is currently in creation: Is there an unresolvable circular reference or an asynchronous initialization dependency?
```

## Explanation

The circular dependency occurs because:

1. `OrderService` has a dependency on `UserService` (via `@Autowired private UserService userService`)
2. `UserService` has a dependency on `OrderService` (via `@Autowired private OrderService orderService`)

When Spring tries to create these beans:
- It starts creating `OrderService` but needs `UserService`
- It starts creating `UserService` but needs `OrderService`
- Since `OrderService` is still being created, Spring cannot inject it into `UserService`
- This creates an unresolvable circular reference

## Why Facades Are Not Redundant

Facades (like `OrderFacade`) break this circular dependency by:
- Acting as middleware between services
- Allowing services to remain decoupled
- Preventing direct dependencies between services that would create cycles
- Enabling a clean separation of concerns

The facade pattern is essential for maintaining a healthy dependency graph in Spring applications.
