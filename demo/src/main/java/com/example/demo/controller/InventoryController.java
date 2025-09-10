@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryEntryRepository entryRepository;
    private final ProductRepository productRepository;

    @PostMapping("/adjust")
    @Transactional
    public ResponseEntity<InventoryEntry> adjust(@RequestBody InventoryEntry req) {
        return productRepository.findById(req.getProductId()).map(product -> {
            product.setQuantityOnHand(product.getQuantityOnHand() + req.getQtyChange());
            productRepository.save(product);
            InventoryEntry entry = new InventoryEntry();
            entry.setProductId(req.getProductId());
            entry.setQtyChange(req.getQtyChange());
            entry.setReason(req.getReason());
            entry.setCreatedAt(LocalDateTime.now());
            return ResponseEntity.ok(entryRepository.save(entry));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/movements")
    public List<InventoryEntry> getMovements(@RequestParam(required = false) Long productId) {
        if (productId != null) return entryRepository.findByProductId(productId);
        return entryRepository.findAll();
    }
}