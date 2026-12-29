#include <stdio.h>
#include <stdint.h>
#include "../../gfx/vk_android/vka_bc_alias.h"
static int fails;
#define CHECK(c, ...) do { if (!(c)) { fails++; printf("FAIL %s:%d: ", __FILE__, __LINE__); printf(__VA_ARGS__); printf("\n"); } } while (0)
static void test_clip(void) {
    vka_bc_rect b={3,1,2,2}, p={0};
    CHECK(vka_bc_alias_clip(4,2,13,7,4,4,&b,&p),"edge clip rejected");
    CHECK(b.w==1 && b.h==1 && p.x==12 && p.y==4 && p.w==1 && p.h==3,"edge clip incorrect");
    b=(vka_bc_rect){0,0,1,1};
    CHECK(vka_bc_alias_clip(1,1,3,3,4,4,&b,&p) && p.w==3 && p.h==3,"partial tail mip incorrect");
    CHECK(!vka_bc_alias_clip(2,2,4,4,4,4,&b,&p),"mismatched grid accepted");
    b=(vka_bc_rect){4,0,1,1};
    CHECK(!vka_bc_alias_clip(4,2,13,7,4,4,&b,&p),"out-of-range block accepted");
}
static void test_expand(void) {
    vka_bc_rect b={0},p={0};
    CHECK(vka_bc_alias_px_to_blk(13,7,4,4,(vka_bc_rect){5,2,8,5},&b,&p),"unaligned rect rejected");
    CHECK(b.x==1 && b.y==0 && b.w==3 && b.h==2 && p.x==4 && p.y==0 && p.w==9 && p.h==7,"unaligned expansion incorrect");
    CHECK(vka_bc_alias_px_to_blk(13,7,4,4,(vka_bc_rect){12,6,1,1},&b,&p),"edge pixel rejected");
    CHECK(b.x==3 && b.y==1 && b.w==1 && b.h==1 && p.w==1 && p.h==3,"edge pixel expansion incorrect");
}
static void test_queue(void) {
    vka_bc_dirty_queue q={0};
    vka_bc_dirty_rect outer={0,0,1,1000,1080,16,16}, inner={0,0,1,1015,1095,1,1};
    vka_bc_alias_queue_add(&q,&outer); vka_bc_alias_queue_add(&q,&inner);
    CHECK(q.nrect==1 && !q.full,"contained rect not coalesced");
    for(uint32_t i=0;i<8;i++){vka_bc_dirty_rect r={0,0,1,i*32,0,1,1};vka_bc_alias_queue_add(&q,&r);}
    CHECK(q.nrect==8 && q.full,"queue did not escalate at capacity");
    q=(vka_bc_dirty_queue){0};
    vka_bc_dirty_rect huge={0,0,1,UINT32_MAX-2,0,8,1}, tiny={0,0,1,UINT32_MAX-1,0,1,1};
    vka_bc_alias_queue_add(&q,&huge);vka_bc_alias_queue_add(&q,&tiny);
    CHECK(q.nrect==1,"overflow-safe containment failed");
}
int main(void) {
    test_clip();test_expand();test_queue();
    printf("t_android_bc_alias: %s (%d failures)\n",fails?"FAILED":"ok",fails);
    return fails!=0;
}
