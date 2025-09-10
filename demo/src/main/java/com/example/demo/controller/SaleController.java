@RestController
@RequestMapping("/api/v1/sales")
@RequiredArgsConstructor
public class SaleController {
    private final SaleRepository saleRepository;
    private final SaleItemRepository itemRepository;
    private final ProductRepository productRepository;

    @GetMapping
    public List<Sale> getAll(@RequestParam(required = false) Long userId,
                             @RequestParam(required = false) LocalDate from,
                             @RequestParam(required = false) LocalDate to) {
        // TODO: filter logic, for MVP just return all
        return saleRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sale> getById(@PathVariable Long id) {
        return saleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Sale> create(@RequestBody SaleRequest req) {
        // 1. Check stock availability
        for (SaleItemRequest item : req.getItems()) {
            Product p = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            if (p.getQuantityOnHand() < item.getQty()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
        }
        // 2. Create Sale
        Sale sale = new Sale();
        sale.setDate(LocalDate.now());
        sale.setUserId(req.getUserId());
        sale.setTotal(0.0);
        sale = saleRepository.save(sale);

        double total = 0;
        for (SaleItemRequest itemReq : req.getItems()) {
            Product p = productRepository.findById(itemReq.getProductId()).get();
            p.setQuantityOnHand(p.getQuantityOnHand() - itemReq.getQty());
            productRepository.save(p);

            SaleItem item = new SaleItem();
            item.setSaleId(sale.getId());
            item.setProductId(p.getId());
            item.setQty(itemReq.getQty());
            item.setUnitPrice(p.getUnitPrice());
            itemRepository.save(item);

            total += itemReq.getQty() * p.getUnitPrice();
        }
        sale.setTotal(total);
        return ResponseEntity.ok(saleRepository.save(sale));
    }
}