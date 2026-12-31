| Scope     | Result of `service1 == service2` | Calls to `init()` | Calls to `destroy()` |
|-----------|----------------------------------|------------------|----------------------|
| Singleton | `true`                           | Once             | Once                 |
| Prototype | `false`                          | Twice            | No calls             |